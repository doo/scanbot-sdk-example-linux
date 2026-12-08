#include <stdio.h>
#include <stdlib.h>

#include <snippets/document/document_straightener.h>
#include <utils/utils.h>

scanbotsdk_error_code_t straighten_document(scanbotsdk_image_t *image, const char *save_path) {
    scanbotsdk_error_code_t ec = SCANBOTSDK_OK;

    scanbotsdk_document_straightening_result_t *result = NULL;
    scanbotsdk_document_straightening_parameters_t *straightening_params = NULL;
    scanbotsdk_document_straightener_t *straightener = NULL;
    scanbotsdk_image_t *straightened_image = NULL;
    scanbotsdk_save_image_options_t *save_options = NULL;
    scanbotsdk_document_detection_status_t status;
    const char *status_str = NULL;

    scanbotsdk_aspect_ratio_t *aspect_ratios[4] = {0};

    ec = scanbotsdk_aspect_ratio_create(5.0, 7.0, &aspect_ratios[0]);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "aspect_ratio_create(5:7): %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_aspect_ratio_create(1.0, 1.0, &aspect_ratios[1]);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "aspect_ratio_create(1:1): %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_aspect_ratio_create(16.0, 9.0, &aspect_ratios[2]);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "aspect_ratio_create(16:9): %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_aspect_ratio_create(3.0, 4.0, &aspect_ratios[3]);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "aspect_ratio_create(3:4): %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightening_parameters_create(
        0.03,
        SCANBOTSDK_DOCUMENT_STRAIGHTENING_MODE_STRAIGHTEN,
        aspect_ratios,
        4,
        SCANBOTSDK_PARTIALLY_VISIBLE_DOCUMENTS_HANDLING_MODE_INPAINTING,
        false,
        &straightening_params
    );
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightening_parameters_create: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightener_create(&straightener);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightener_create: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightener_run(
        straightener,
        image,
        straightening_params,
        &result
    );
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straighten: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_straightening_result_get_status(result, &status);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightening_result_get_status: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    ec = scanbotsdk_document_detection_status_t_to_string(status, &status_str);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_detection_status_t_to_string: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    printf("Document Detection status: %s\n", status_str);

    ec = scanbotsdk_document_straightening_result_get_straightened_image(result, &straightened_image);
    if (ec != SCANBOTSDK_OK) { fprintf(stderr, "document_straightening_result_get_straightened_image: %d: %s\n", ec, error_message(ec)); goto cleanup; }

    if (straightened_image == NULL) {
        fprintf(stderr, "No straightened image returned.\n");
        goto cleanup;
    }

    if (save_path && save_path[0] != '\0') {
        ec = scanbotsdk_save_image_options_create_with_defaults(&save_options);
        if (ec != SCANBOTSDK_OK) { fprintf(stderr, "save_image_options_create_with_defaults: %d: %s\n", ec, error_message(ec)); goto cleanup; }

        ec = scanbotsdk_image_save(straightened_image, save_path, save_options);
        if (ec != SCANBOTSDK_OK) { fprintf(stderr, "image_save: %d: %s\n", ec, error_message(ec)); goto cleanup; }

        printf("Saved straightened image to: %s\n", save_path);
    }

cleanup:
    scanbotsdk_save_image_options_free(save_options);
    scanbotsdk_document_straightener_free(straightener);
    scanbotsdk_document_straightening_result_free(result);
    scanbotsdk_document_straightening_parameters_free(straightening_params);

    scanbotsdk_aspect_ratio_free(aspect_ratios[0]);
    scanbotsdk_aspect_ratio_free(aspect_ratios[1]);
    scanbotsdk_aspect_ratio_free(aspect_ratios[2]);
    scanbotsdk_aspect_ratio_free(aspect_ratios[3]);

    return ec;
}
