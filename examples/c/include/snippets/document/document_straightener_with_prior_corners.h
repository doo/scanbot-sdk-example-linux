#ifndef DOCUMENT_STRAIGHTENER_WITH_PRIOR_CORNERS_H
#define DOCUMENT_STRAIGHTENER_WITH_PRIOR_CORNERS_H

#include <ScanbotSDK.h>

scanbotsdk_error_code_t straighten_document_with_prior_corners(scanbotsdk_image_t *image, scanbotsdk_pointf_t prior_corners[4], const char *save_path);

#endif
