from scanbotsdk import *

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
