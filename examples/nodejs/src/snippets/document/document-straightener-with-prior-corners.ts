import * as ScanbotSDK from "scanbotsdk";

export class DocumentStraightenerWithPriorCornersSnippet {
  public static async run(image: ScanbotSDK.ImageRef): Promise<void> {
    // Apriori known document corners, normalized to [0, 1] and given clockwise:
    // top-left, top-right, bottom-right, bottom-left.
    // Provide them only if known with high confidence (e.g. from a user interaction).
    const priorCorners = [
      { x: 0.05, y: 0.05 },
      { x: 0.95, y: 0.05 },
      { x: 0.95, y: 0.95 },
      { x: 0.05, y: 0.95 }
    ];

    await using straightener = await ScanbotSDK.DocumentStraightener.create();
    await using result = await straightener.runWithPriorCorners(
      image,
      priorCorners,
      new ScanbotSDK.DocumentStraighteningParameters()
    );

    // The straightened image can be accessed via result.straightenedImage and saved or further processed as needed.
  }
}
