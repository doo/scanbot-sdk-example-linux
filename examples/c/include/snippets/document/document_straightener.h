#ifndef DOCUMENT_STRAIGHTENER_H
#define DOCUMENT_STRAIGHTENER_H

#include <ScanbotSDK.h>

scanbotsdk_error_code_t straighten_document(scanbotsdk_image_t *image);
scanbotsdk_error_code_t straighten_document_with_prior_corners(scanbotsdk_image_t *image);

#endif
