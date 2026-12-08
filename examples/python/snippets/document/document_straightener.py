import os
from typing import Optional

from scanbotsdk import *

def straighten_document(image: ImageRef, save_path: Optional[str] = None):
    params = DocumentStraighteningParameters()
    params.straightening_mode = DocumentStraighteningMode.STRAIGHTEN
    params.aspect_ratios = [
        AspectRatio(width=5.0, height=7.0),
        AspectRatio(width=1.0, height=1.0),
        AspectRatio(width=16.0, height=9.0),
        AspectRatio(width=3.0, height=4.0)
    ]

    straightener = DocumentStraightener()
    result: DocumentStraighteningResult = straightener.run(image=image, parameters=params)

    print(f"Detection status: {result.status.name}")

    # The straightened image can be accessed via result.straightened_image and saved or further processed as needed.
    if save_path and result.straightened_image:
        result.straightened_image.save_image(save_path, SaveImageOptions())
        print(f"Saved straightened image to: {os.path.abspath(save_path)}")
