package io.scanbot.sdk.snippets.document;
import java.util.List;

import io.scanbot.sdk.documentscanner.DocumentStraightener;
import io.scanbot.sdk.documentscanner.DocumentStraighteningMode;
import io.scanbot.sdk.documentscanner.DocumentStraighteningParameters;
import io.scanbot.sdk.documentscanner.DocumentStraighteningResult;
import io.scanbot.sdk.geometry.AspectRatio;
import io.scanbot.sdk.geometry.PointF;
import io.scanbot.sdk.image.ImageRef;

public class DocumentStraightenerSnippet {
   public static void run(ImageRef image) throws Exception {
        DocumentStraighteningParameters params = new DocumentStraighteningParameters();
        params.setStraighteningMode(DocumentStraighteningMode.STRAIGHTEN);
        params.setAspectRatios(List.of(
            new AspectRatio(5.0, 7.0),
            new AspectRatio(1.0, 1.0),
            new AspectRatio(16.0, 9.0),
            new AspectRatio(3.0, 4.0)
        ));

        try (
            DocumentStraightener straightener = new DocumentStraightener();
            DocumentStraighteningResult result = straightener.run(image, params)
        ) {
            // The straightened image can be accessed via result.getStraightenedImage() and saved or further processed as needed.
        }
    }

    public static void runWithPriorCorners(ImageRef image) throws Exception {
        // Apriori known document corners, normalized to [0, 1] and given clockwise:
        // top-left, top-right, bottom-right, bottom-left.
        // Provide them only if known with high confidence (e.g. from a user interaction).
        List<PointF> priorCorners = List.of(
            new PointF(0.05f, 0.05f),
            new PointF(0.95f, 0.05f),
            new PointF(0.95f, 0.95f),
            new PointF(0.05f, 0.95f)
        );

        try (
            DocumentStraightener straightener = new DocumentStraightener();
            DocumentStraighteningResult result = straightener.runWithPriorCorners(image, priorCorners, new DocumentStraighteningParameters())
        ) {
            // The straightened image can be accessed via result.getStraightenedImage() and saved or further processed as needed.
        }
    }
}
