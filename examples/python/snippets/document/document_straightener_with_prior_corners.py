import os
from typing import List, Optional

from scanbotsdk import *


# Document corners known in advance, normalized to [0, 1] and given clockwise:
# top-left, top-right, bottom-right, bottom-left.
# Provide them only if known with high confidence (e.g. from a user interaction).
def straighten_document_with_prior_corners(image: ImageRef, prior_corners: List[PointF], save_path: Optional[str] = None):
    straightener = DocumentStraightener()
    result: DocumentStraighteningResult = straightener.run_with_prior_corners(
        image=image,
        prior_corners_normalized=prior_corners,
        parameters=DocumentStraighteningParameters(),
    )

    print(f"Detection status: {result.status.name}")

    # The straightened image can be accessed via result.straightened_image and saved or further processed as needed.
    if save_path and result.straightened_image:
        result.straightened_image.save_image(save_path, SaveImageOptions())
        print(f"Saved straightened image to: {os.path.abspath(save_path)}")
