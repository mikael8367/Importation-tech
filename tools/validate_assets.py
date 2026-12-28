#!/usr/bin/env python3
"""Lightweight Minecraft 1.12 asset checks using only Python's standard library."""
import json
import struct
import sys
import zlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/importationtech"
errors = []


def read_png(path: Path) -> None:
    data = path.read_bytes()
    if not data.startswith(b"\x89PNG\r\n\x1a\n"):
        raise ValueError("invalid PNG signature")
    pos = 8
    seen_ihdr = seen_iend = False
    idat = bytearray()
    width = height = 0
    while pos < len(data):
        if pos + 12 > len(data):
            raise ValueError("truncated PNG chunk")
        length = struct.unpack(">I", data[pos:pos + 4])[0]
        kind = data[pos + 4:pos + 8]
        end = pos + 8 + length
        if end + 4 > len(data):
            raise ValueError("chunk length exceeds file")
        payload = data[pos + 8:end]
        expected_crc = struct.unpack(">I", data[end:end + 4])[0]
        actual_crc = zlib.crc32(kind + payload) & 0xffffffff
        if expected_crc != actual_crc:
            raise ValueError(f"bad CRC in {kind.decode('ascii', 'replace')} chunk")
        if kind == b"IHDR":
            if seen_ihdr or length != 13:
                raise ValueError("missing, duplicate, or invalid IHDR")
            width, height = struct.unpack(">II", payload[:8])
            if not width or not height:
                raise ValueError("zero-sized texture")
            seen_ihdr = True
        elif kind == b"IDAT":
            if not seen_ihdr:
                raise ValueError("IDAT before IHDR")
            idat.extend(payload)
        elif kind == b"IEND":
            if length != 0:
                raise ValueError("invalid IEND")
            seen_iend = True
            pos = end + 4
            break
        pos = end + 4
    if not seen_ihdr or not seen_iend or pos != len(data):
        raise ValueError("incomplete PNG or trailing data")
    # Validate the compressed stream, not just the file signature/chunk headers.
    zlib.decompress(bytes(idat))
    return width, height


def check_json_assets() -> None:
    for path in ASSETS.rglob("*.json"):
        try:
            doc = json.loads(path.read_text(encoding="utf-8"))
        except Exception as exc:
            errors.append(f"{path.relative_to(ROOT)}: invalid JSON: {exc}")
            continue
        rel = path.relative_to(ASSETS)
        if not isinstance(doc, dict):
            continue
        if rel.parts[0] == "blockstates":
            def check_blockstate_models(value):
                if isinstance(value, dict):
                    for key, child in value.items():
                        if key == "model" and isinstance(child, str) and child.startswith("importationtech:"):
                            model_id = child.split(":", 1)[1]
                            model_path = ASSETS / "models" / "block" / (model_id + ".json")
                            if not model_path.is_file():
                                errors.append(f"{path.relative_to(ROOT)}: missing referenced model {model_path.relative_to(ROOT)}")
                        else:
                            check_blockstate_models(child)
                elif isinstance(value, list):
                    for child in value:
                        check_blockstate_models(child)
            check_blockstate_models(doc)
        if rel.parts[:1] == ("models",):
            parent = doc.get("parent")
            if isinstance(parent, str) and parent.startswith("importationtech:"):
                parent_id = parent.split(":", 1)[1]
                parent_path = ASSETS / "models" / (parent_id + ".json")
                if not parent_path.is_file():
                    errors.append(f"{path.relative_to(ROOT)}: missing referenced parent model {parent_path.relative_to(ROOT)}")
            textures = doc.get("textures", {})
            if isinstance(textures, dict):
                for key, value in textures.items():
                    if isinstance(value, str) and value.startswith("minecraft:"):
                        errors.append(f"{path.relative_to(ROOT)}: vanilla texture reference {key}={value}")
                    if isinstance(value, str) and value.startswith("importationtech:"):
                        target = ASSETS / "textures" / (value.split(":", 1)[1] + ".png")
                        if not target.is_file():
                            errors.append(f"{path.relative_to(ROOT)}: missing referenced texture {target.relative_to(ROOT)}")


def check_png_assets() -> None:
    for path in (ASSETS / "textures").rglob("*.png"):
        try:
            read_png(path)
        except Exception as exc:
            errors.append(f"{path.relative_to(ROOT)}: invalid PNG: {exc}")


if __name__ == "__main__":
    check_json_assets()
    check_png_assets()
    if errors:
        print("Asset validation failed:")
        for error in errors:
            print(" -", error)
        sys.exit(1)
    print("Asset validation passed: JSON is valid, PNG files decode, and no vanilla textures are referenced.")
