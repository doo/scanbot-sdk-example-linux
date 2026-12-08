import * as ScanbotSDK from "scanbotsdk";

export class DocumentStraightenerWithPriorCornersSnippet {
  // Document corners known in advance, normalized to [0, 1] and given clockwise:
  // top-left, top-right, bottom-right, bottom-left.
  // Provide them only if known with high confidence (e.g. from a user interaction).
  public static async run(
    image: ScanbotSDK.ImageRef,
    priorCorners: { x: number; y: number }[],
    savePath?: string
  ): Promise<void> {
    await using straightener = await ScanbotSDK.DocumentStraightener.create();
    await using result = await straightener.runWithPriorCorners(
      image,
      priorCorners,
      new ScanbotSDK.DocumentStraighteningParameters()
    );

    console.log("Detection status: " + result.status);

    // The straightened image can be accessed via result.straightenedImage and saved or further processed as needed.
    if (savePath && result.straightenedImage) {
      await result.straightenedImage.saveImage(savePath, new ScanbotSDK.SaveImageOptions());
      console.log("Saved straightened image to: " + savePath);
    }
  }
}
