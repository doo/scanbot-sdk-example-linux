package io.scanbot.sdk.utils;

public class ExampleUsage {
    public static void print() {
        System.out.println("Scanbot SDK Example");
        System.out.println();
        System.out.println("Usage:");
        System.out.println("  ./gradlew run --args='scan <command> --resource <path/to/resource.jpg> [--license <KEY>]'");
        System.out.println("or");
        System.out.println("  ./gradlew run --args='scan <command> --file <path/to/file.jpg> [--license <KEY>]'");
        System.out.println("or");
        System.out.println("  ./gradlew run --args='analyze <command> --resource <path/to/resource.jpg> [--save <path/to/save.jpg>] [--license <KEY>]'");
        System.out.println("or");
        System.out.println("  ./gradlew run --args='analyze <command> --file <path/to/file.jpg> [--save <path/to/save.jpg>] [--license <KEY>]'");
        System.out.println("or");
        System.out.println("  ./gradlew run --args='enhance <command> --resource <path/to/resource.jpg> [--save <path/to/save.jpg>] [--mask <path/to/mask.jpg>] [--mask-resource <path/to/mask-resource.jpg>] [--corners <x1,y1,x2,y2,x3,y3,x4,y4>] [--license <KEY>]'");
        System.out.println("or");
        System.out.println("  ./gradlew run --args='enhance <command> --file <path/to/file.jpg> [--save <path/to/save.jpg>] [--mask <path/to/mask.jpg>] [--mask-resource <path/to/mask-resource.jpg>] [--corners <x1,y1,x2,y2,x3,y3,x4,y4>] [--license <KEY>]'");
        System.out.println();
        System.out.println("  ./gradlew run --args='parse <command> --text \"<input>\" [--license <KEY>]'");
        System.out.println();
        System.out.println("Available scan commands:");
        System.out.println("  barcode | document | check | credit_card | document_data_extractor | medical_certificate | mrz | ocr | text_pattern | vin");
        System.out.println();
        System.out.println("Available analyze commands:");
        System.out.println("  analyze_multi_page | crop_analyze");
        System.out.println();
        System.out.println("Available enhance commands:");
        System.out.println("  straighten_document | straighten_document_with_prior_corners | cleanup_document");
        System.out.println();
        System.out.println("Available parse commands:");
        System.out.println("  mrz | barcode_doc");
        System.out.println();
        System.out.println("Note:");
        System.out.println("  The --save argument is optional and used with analyze/crop_analyze and all enhance commands.");
        System.out.println("  The --corners argument is required for enhance/straighten_document_with_prior_corners.");
        System.out.println("      Document corners normalized to [0, 1], clockwise from top-left.");
        System.out.println("  The --mask or --mask-resource argument is required for enhance/cleanup_document.");
        System.out.println("  The --license argument is optional. If not provided, the program will use placeholder variable <SCANBOTSDK_LICENSE>.");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  ./gradlew run --args='scan barcode --file images/example.jpg --license <KEY>'");
        System.out.println("  ./gradlew run --args='analyze analyze_multi_page --resource files/doc.pdf --license <KEY>'");
        System.out.println("  ./gradlew run --args='analyze crop_analyze --file images/doc.jpg --save out/crop.jpg --license <KEY>'");
        System.out.println("  ./gradlew run --args='enhance straighten_document --file images/doc.jpg --save out/straightened.jpg --license <KEY>'");
        System.out.println("  ./gradlew run --args='enhance straighten_document_with_prior_corners --file images/doc.jpg --corners 0.05,0.05,0.95,0.05,0.95,0.95,0.05,0.95 --save out/straightened.jpg --license <KEY>'");
        System.out.println("  ./gradlew run --args='enhance cleanup_document --file ../../test-scripts/test-images/highlighted.png --mask ../../test-scripts/test-images/highlighted_mask_001.png --save out/cleaned.jpg --license <KEY>'");
        System.out.println("  ./gradlew run --args='parse mrz --text \"P<UTOERIKSSON<<ANNA<MARIA<<<<<<\" --license <KEY>'");
        System.out.println();
    }
}