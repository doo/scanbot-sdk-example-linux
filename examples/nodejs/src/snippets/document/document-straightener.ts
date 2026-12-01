import * as ScanbotSDK from "scanbotsdk";
import { AspectRatio } from "scanbotsdk";

export class DocumentStraightenerSnippet {
  public static async run(image: ScanbotSDK.ImageRef): Promise<void> {
    var params = new ScanbotSDK.DocumentStraighteningParameters();
    params.straighteningMode = "STRAIGHTEN";
    params.aspectRatios =[
      new AspectRatio({ width: 5.0, height: 7.0 }),
      new AspectRatio({ width: 1.0, height: 1.0 }),
      new AspectRatio({ width: 16.0, height: 9.0 }),
      new AspectRatio({ width: 3.0, height: 4.0 })
    ];

    // `await using` ensures both straightener and result are properly disposed
    // when the scope ends, as they hold unmanaged resources.
    await using straightener = await ScanbotSDK.DocumentStraightener.create();
    await using result = await straightener.run(image, params);

    // The straightened image can be accessed via result.straightenedImage and saved or further processed as needed.
  }

  public static async runWithPriorCorners(image: ScanbotSDK.ImageRef): Promise<void> {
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
