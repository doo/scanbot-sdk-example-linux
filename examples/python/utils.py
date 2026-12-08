from typing import Dict, List, Optional
from scanbotsdk import *
from pathlib import Path
import sys


def create_image_ref(path: str) -> ImageRef:
    p = Path(path).expanduser().resolve()
    if not p.is_file():
        raise FileNotFoundError(f"Image file not found: {p}")
    return ImageRef.from_path(str(p))


def print_generic_document(doc: Optional[GenericDocument]):
    if doc is None:
        print("Document is None")
        return

    print(f"Type: {doc.type.name} {doc.type.full_name}")

    if doc.fields:
        print("Fields:")
        for field in doc.fields:
            value_text = field.value.text if field.value else None
            print(f"{field.type.name}: {value_text}")

    if doc.children:
        print("Children:")
        for child in doc.children:
            print_generic_document(child)


def parse_flags(tokens) -> Dict:
    flags = {}
    tokens_list = list(tokens)
    i = 0
    while i < len(tokens_list):
        token = tokens_list[i]
        if not token.startswith("--"):
            sys.stderr.write(f"Unexpected token: {token}\n")
            break
        # get next value if present and not another flag
        next_val = tokens_list[i + 1] if i < len(tokens_list) - 1 else None
        if next_val is None or next_val.startswith("--"):
            flags[token] = "true"
            i += 1
        else:
            flags[token] = next_val
            i += 2
    return flags


def parse_corners(text: Optional[str]) -> Optional[List[PointF]]:
    """Parses "x1,y1,x2,y2,x3,y3,x4,y4" with values in [0, 1]."""
    try:
        values = [float(v) for v in (text or "").split(",")]
    except ValueError:
        return None
    if len(values) != 8 or not all(0.0 <= v <= 1.0 for v in values):
        return None
    return [PointF(x=values[i], y=values[i + 1]) for i in range(0, 8, 2)]


def print_usage():
    print("Scanbot SDK Example\n")
    print("Usage:")
    print("  python main.py scan <command> --file <path/to/file.jpg> [--license <KEY>]")
    print("  python main.py analyze <command> --file <path/to/file> [--save <path/to/save>] [--license <KEY>]")
    print("  python main.py enhance <command> --file <path/to/file.jpg> [--save <path/to/save>] [--mask <path/to/mask>] [--corners <x1,y1,x2,y2,x3,y3,x4,y4>] [--license <KEY>]")
    print("  python main.py parse <command> --text \"<input>\" [--license <KEY>]")
    print("  python main.py live <command> --device <device_name> [--license <KEY>] --preview --use_tensorrt\n")

    print("Available commands:")
    print("  scan | analyze | enhance | parse | live\n")

    print("Available scan commands:")
    print(
        "  barcode | document | check | credit_card | document_data_extractor | medical_certificate | mrz | ocr | text_pattern | vin\n")
    print("Available analyze commands:")
    print("  analyze_multi_page | crop_analyze\n")
    print("Available enhance commands:")
    print("  straighten_document | straighten_document_with_prior_corners | cleanup_document\n")
    print("Available parse commands:")
    print("  mrz | barcode_doc\n")
    print("Available live commands:")
    print("  barcode | document\n")

    print("Note:")
    print("  --save is optional for analyze/crop_analyze and all enhance commands.")
    print("  --corners is required for enhance/straighten_document_with_prior_corners.")
    print("      Document corners normalized to [0, 1], clockwise from top-left.")
    print("  --mask is required for enhance/cleanup_document.")
    print("  --license is optional, default is \"<SCANBOTSDK-LICENSE>\".")
    print("  --device is required for live command (e.g. libcamera or jetson_csi).\n")
    print("  --use_tensorrt is optional for live command to enable TensorRtAccelerator")

    print("Examples:")
    print("  python main.py scan barcode --file images/example.jpg --license <KEY>")
    print("  python main.py analyze analyze_multi_page --file files/doc.pdf --license <KEY>")
    print("  python main.py analyze crop_analyze --file images/doc.jpg --save out/crop.jpg --license <KEY>")
    print("  python main.py enhance straighten_document --file images/doc.jpg --save out/straightened.jpg --license <KEY>")
    print("  python main.py enhance straighten_document_with_prior_corners --file images/doc.jpg --corners 0.05,0.05,0.95,0.05,0.95,0.95,0.05,0.95 --save out/straightened.jpg --license <KEY>")
    print("  python main.py enhance cleanup_document --file ../../test-scripts/test-images/highlighted.png --mask ../../test-scripts/test-images/highlighted_mask_001.png --save out/cleaned.jpg --license <KEY>")
    print("  python main.py parse mrz --text \"P<UTOERIKSSON<<ANNA<MARIA<<<<<<\" --license <KEY>")
    print("  python main.py live barcode --device jetson_csi --license <KEY>")
    print()
