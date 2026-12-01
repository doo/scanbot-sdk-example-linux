from scanbotsdk import *

def straighten_document(image: ImageRef):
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

    # The straightened image can be accessed via result.straightened_image and saved or further processed as needed.


def straighten_document_with_prior_corners(image: ImageRef):
    # Apriori known document corners, normalized to [0, 1] and given clockwise:
    # top-left, top-right, bottom-right, bottom-left.
    # Provide them only if known with high confidence (e.g. from a user interaction).
    prior_corners = [
        PointF(x=0.05, y=0.05),
        PointF(x=0.95, y=0.05),
        PointF(x=0.95, y=0.95),
        PointF(x=0.05, y=0.95),
    ]

    straightener = DocumentStraightener()
    result: DocumentStraighteningResult = straightener.run_with_prior_corners(
        image=image,
        prior_corners_normalized=prior_corners,
        parameters=DocumentStraighteningParameters(),
    )

    # The straightened image can be accessed via result.straightened_image and saved or further processed as needed.
