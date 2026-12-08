package io.scanbot.sdk.snippets.document;
import java.util.List;

import io.scanbot.sdk.documentscanner.DocumentStraightener;
import io.scanbot.sdk.documentscanner.DocumentStraighteningMode;
import io.scanbot.sdk.documentscanner.DocumentStraighteningParameters;
import io.scanbot.sdk.documentscanner.DocumentStraighteningResult;
import io.scanbot.sdk.geometry.AspectRatio;
import io.scanbot.sdk.image.ImageRef;
import io.scanbot.sdk.image.SaveImageOptions;

public class DocumentStraightenerSnippet {
   public static void run(ImageRef image, String savePath) throws Exception {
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
            System.out.println("Detection status: " + result.getStatus());

            // The straightened image can be accessed via result.getStraightenedImage() and saved or further processed as needed.
            if (savePath != null && result.getStraightenedImage() != null) {
                result.getStraightenedImage().saveImage(savePath, new SaveImageOptions());
                System.out.println("Saved straightened image to: " + savePath);
            }
        }
    }
}
