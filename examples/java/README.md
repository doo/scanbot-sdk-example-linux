# Scanbot SDK for Linux – Java Example

### Setup

Open `build.gradle` and replace the constant with the actual version number of the SDK you want to install.

```groovy
def SCANBOTSDK_VERSION = "<SCANBOTSDK_VERSION>" // e.g., 9.0.0
```  

## Usage
The example supports four commands: **scan**, **analyze**, **enhance**, and **parse**.
```bash
./gradlew run --args='scan <subcommand> --file <path/to/file.jpg> [--license <KEY>]'
./gradlew run --args='scan <subcommand> --resource <path/to/resource.jpg> [--license <KEY>]'
./gradlew run --args='analyze <subcommand> --file <path/to/file.jpg> [--save <out.jpg>] [--license <KEY>]'
./gradlew run --args='analyze <subcommand> --resource <path/to/resource.jpg> [--save <out.jpg>] [--license <KEY>]'
./gradlew run --args='enhance <subcommand> --file <path/to/file.jpg> [--save <out.jpg>] [--mask <path/to/mask.jpg>] [--mask-resource <path/to/mask-resource.jpg>] [--corners <x1,y1,x2,y2,x3,y3,x4,y4>] [--license <KEY>]'
./gradlew run --args='parse <subcommand> --text "<input>" [--license <KEY>]'
```

## Example
```bash
./gradlew run --args='scan barcode --file images/example.jpg --license <KEY>'
./gradlew run --args='analyze analyze_multi_page --resource files/doc.pdf --license <KEY>'
./gradlew run --args='analyze crop_analyze --file images/doc.jpg --save out/crop.jpg --license <KEY>'
./gradlew run --args='enhance straighten_document --file images/doc.jpg --save out/straightened.jpg --license <KEY>'
./gradlew run --args='enhance straighten_document_with_prior_corners --file images/doc.jpg --corners 0.05,0.05,0.95,0.05,0.95,0.95,0.05,0.95 --save out/straightened.jpg --license <KEY>'
./gradlew run --args='enhance cleanup_document --file ../../test-scripts/test-images/highlighted.png --mask ../../test-scripts/test-images/highlighted_mask_001.png --save out/cleaned.jpg --license <KEY>'
./gradlew run --args='parse mrz --text "P<UTOERIKSSON<<ANNA<MARIA<<<<<<" --license <KEY>'
```

## API References
👉 [Scanbot SDK Java API Documentation](https://scanbotsdk.github.io/documentation/document-scanner-sdk/linux/java-api/)
