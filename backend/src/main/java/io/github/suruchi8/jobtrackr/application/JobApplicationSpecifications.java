package io.github.suruchi8.jobtrackr.application;

import org.springframework.data.jpa.domain.Specification;

final class JobApplicationSpecifications {
    private JobApplicationSpecifications() {
    }

    static Specification<JobApplication> belongsTo(Long userId) {
        return (root, query, cb)
                -> cb.equal(root.get("user").get("id"), userId);
    }

    static Specification<JobApplication> hasStatus(ApplicationStatus status) {
        return (root, query, cb) -> status == null ? null
                : cb.equal(root.get("status"), status);
    }

    static Specification<JobApplication> matches(String text)
    {
        return (root, query, cb) ->
        {
            if (text == null || text.isBlank())
            {
                return null;
            }
            String likePattern = "%" + text.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("position")), likePattern),
                    cb.like(cb.lower(root.get("company")), likePattern),
                    cb.like(cb.lower(root.get("location")), likePattern)
            );


        };
    }
}