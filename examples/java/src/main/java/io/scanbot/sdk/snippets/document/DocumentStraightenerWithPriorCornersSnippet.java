package io.scanbot.sdk.snippets.document;

import java.util.List;

import io.scanbot.sdk.documentscanner.DocumentStraightener;
import io.scanbot.sdk.documentscanner.DocumentStraighteningParameters;
import io.scanbot.sdk.documentscanner.DocumentStraighteningResult;
import io.scanbot.sdk.geometry.PointF;
import io.scanbot.sdk.image.ImageRef;
import io.scanbot.sdk.image.SaveImageOptions;

public class DocumentStraightenerWithPriorCornersSnippet {
    // Document corners known in advance, normalized to [0, 1] and given clockwise:
    // top-left, top-right, bottom-right, bottom-left.
    // Provide them only if known with high confidence (e.g. from a user interaction).
    public static void run(ImageRef image, List<PointF> priorCorners, String savePath) throws Exception {
        try (
            DocumentStraightener straightener = new DocumentStraightener();
            DocumentStraighteningResult result = straightener.runWithPriorCorners(image, priorCorners, new DocumentStraighteningParameters())
        ) {
            System.out.println("Detection status: " + result.getStatus());

            // The straightened image can be accessed via result.getStraightenedImage() and saved or further processed as needed.
            if (savePath != null && result.getStraightenedImage() != null) {
                result.getStraightenedImage().saveImage(savePath, new SaveImageOptions());
                System.out.println("Saved straightened image to: " + savePath);
            }
        }
    }
}
