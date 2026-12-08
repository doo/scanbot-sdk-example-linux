#ifndef DOCUMENT_STRAIGHTENER_H
#define DOCUMENT_STRAIGHTENER_H

#include <ScanbotSDK.h>

scanbotsdk_error_code_t straighten_document(scanbotsdk_image_t *image, const char *save_path);

#endif
