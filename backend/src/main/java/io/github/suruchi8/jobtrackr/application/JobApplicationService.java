package io.github.suruchi8.jobtrackr.application;

import io.github.suruchi8.jobtrackr.common.NotFoundException;
import io.github.suruchi8.jobtrackr.common.PageResponse;
import io.github.suruchi8.jobtrackr.user.UserRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import static io.github.suruchi8.jobtrackr.application.JobApplicationSpecifications.*;

@Service
@Transactional(readOnly = true)
public class JobApplicationService {

    private final JobApplicationRepository applications;
    private final UserRepository users;

    public JobApplicationService(JobApplicationRepository applications, UserRepository users) {
        this.applications = applications;
        this.users = users;
    }

    public PageResponse<JobApplicationResponse> search(Long userId,ApplicationStatus status,String q ,Pageable pageable)
    {
        Specification<JobApplication> spec = Specification.allOf(belongsTo(userId),hasStatus(status),matches(q));
        return PageResponse.from(   //wrap it in clean json
                applications.findAll(spec, pageable)  //ask the database
                .map(JobApplicationResponse::from)  //converts each entity to dto
        );
    }

    public JobApplicationResponse get(Long userId, Long id){

        return JobApplicationResponse.from(find(userId,id));
    }
 @Transactional
    public JobApplicationResponse create(Long userId, JobApplicationRequest request) {
        JobApplication application = new JobApplication(users.getReferenceById(userId));
        copyFields(request,application);
        return JobApplicationResponse.from(applications.save(application));
 }
   @Transactional
    public JobApplicationResponse update(Long userId, Long id, JobApplicationRequest request) {
        JobApplication application = find(userId,id);
       copyFields(request,application);
        return JobApplicationResponse.from(applications.saveAndFlush(application));
   }

   @Transactional
    public JobApplicationResponse changeStatus(Long userId, Long id, ApplicationStatus status) {
        JobApplication application = find(userId,id);
        application.setStatus(status);
        return JobApplicationResponse.from(applications.saveAndFlush(application));
   }

   @Transactional
    public void delete(Long userId, Long id){
        JobApplication application = find(userId,id);
        applications.delete(application);
   }
   private JobApplication find(Long userId, Long id){
        return applications.findByIdAndUserId(id,userId)
                .orElseThrow(() -> new NotFoundException("Job application " + id + " not found"));
   }
   private static void copyFields(JobApplicationRequest request, JobApplication application) {
        application.setCompany(request.company().trim());
        application.setPosition(request.position().trim());
        application.setLocation(request.location());
        application.setJobUrl(request.jobUrl());
        application.setSalaryRange(request.salaryRange());
        application.setStatus(request.status());
        application.setAppliedDate(request.appliedDate());
        application.setNotes(request.notes());
   }

}
