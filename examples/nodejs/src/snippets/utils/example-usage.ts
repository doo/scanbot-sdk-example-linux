export function printUsage(): void {
  console.log(`
Usage:
  npx ts-node src/index.ts <category> <subcommand> [--file <path>] [--save <path>] [--text <value>] [--license <key>]
  npx ts-node src/index.ts enhance <subcommand> --file <path> [--save <path>] [--mask <path>] [--corners <x1,y1,x2,y2,x3,y3,x4,y4>] [--license <key>]

Categories & subcommands:
  scan <barcode | document  | check | credit_card | document_data_extractor  | medical_certificate | mrz | ocr | text_pattern  | vin>
  analyze <analyze_multi_page | crop_analyze>
  enhance <straighten_document | straighten_document_with_prior_corners | cleanup_document>
  parse <mrz  | barcode_doc>

Flags:
  --file <path>       Path to an input image/file on disk
  --save <path>       Path to save outputs
  --mask <path>       Path to cleanup mask image (required for enhance/cleanup_document)
  --corners <list>    Document corners normalized to [0, 1], clockwise from top-left
                      (required for enhance/straighten_document_with_prior_corners)
  --text <value>      Text input for parsers
  --license <key>     Scanbot SDK license key (optional).
                      If not provided, the placeholder variable "<SCANBOTSDK-LICENSE>" is applied.

Examples:
  npx ts-node src/index.ts scan barcode --file images/example.jpg --license <KEY>
  npx ts-node src/index.ts analyze analyze_multi_page --file files/doc.pdf --license <KEY>
  npx ts-node src/index.ts analyze crop_analyze --file images/doc.jpg --save out/crop.jpg --license <KEY>
  npx ts-node src/index.ts enhance straighten_document --file images/doc.jpg --save out/straightened.jpg --license <KEY>
  npx ts-node src/index.ts enhance straighten_document_with_prior_corners --file images/doc.jpg --corners 0.05,0.05,0.95,0.05,0.95,0.95,0.05,0.95 --save out/straightened.jpg --license <KEY>
  npx ts-node src/index.ts enhance cleanup_document --file ../../test-scripts/test-images/highlighted.png --mask ../../test-scripts/test-images/highlighted_mask_001.png --save out/cleaned.jpg --license <KEY>
  npx ts-node src/index.ts parse mrz --text "P<UTOERIKSSON<<ANNA<MARIA<<<<<<" --license <KEY>
`);
}
