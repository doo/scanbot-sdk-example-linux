#include <stdio.h>
#include <stdlib.h>

#include <snippets/document/document_straightener_with_prior_corners.h>
#include <utils/utils.h>

scanbotsdk_error_code_t straighten_document_with_prior_corners(scanbotsdk_image_t *image) {
    scanbotsdk_error_code_t ec = SCANBOTSDK_OK;

    scanbotsdk_document_straightening_result_t *result = NULL;
    scanbotsdk_document_straightening_parameters_t *straightening_params = NULL;
    scanbotsdk_document_straightener_t *straightener = NULL;
    scanbotsdk_image_t *straightened_image = NULL;

    // Apriori known document corners, normalized to [0, 1] and given clockwise:
    // top-left, top-right, bottom-right, bottom-left.
    // Provide them only if known with high confidence (e.g. from a user interaction).
    scanbotsdk_pointf_t prior_corners[4] = {
        {0.05f, 0.05f},
        {0.95f, 0.05f},
        {0.95f, 0.95f},
        {0.05f, 0.95f}
    };

    ec = scanbotsdk_document_straightening_parameters_create_with_defaults(&straightening_params);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightening_parameters_create_with_defaults: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightener_create(&straightener);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightener_create: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightener_run_with_prior_corners(
        straightener,
        image,
        prior_corners,
        4,
        straightening_params,
        &result
    );
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straighten_with_prior_corners: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightening_result_get_straightened_image(result, &straightened_image);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightening_result_get_straightened_image: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    if (straightened_image == NULL) {
        fprintf(stderr, "No straightened image returned.\n");
    }

    /* straightened_image can be saved or processed further here */

cleanup:
    scanbotsdk_document_straightener_free(straightener);
    scanbotsdk_document_straightening_result_free(result);
    scanbotsdk_document_straightening_parameters_free(straightening_params);

    return ec;
}
