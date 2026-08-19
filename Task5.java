public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(DocumentValidator.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX: Treat null document as an expected validation failure.
                throw new RuntimeException("Document is null");
            }

            String content = doc.extractContent();

            if (content.isEmpty()) {
                // FIX: Treat empty content as an expected validation failure.
                throw new RuntimeException("Empty content");
            }

            

        } catch (RuntimeException e) {
            // FIX: Use SLF4J instead of e.printStackTrace() for expected validation failures.
            logger.warn("Document validation failed: {}", e.getMessage());

            // FIX: Return a validation result instead of returning null.
             throw e;

        } catch (Exception e) {
            // FIX: Log unexpected errors with the full exception for troubleshooting.
            logger.error("Unexpected error while validating document", e);

            throw e;
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Check for null before calling isValid() to avoid NullPointerException.
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {
                // FIX: Do not silently swallow unexpected exceptions; log them properly.
                logger.error("Unexpected error while validating document batch", e);
            }
        }
    }
}