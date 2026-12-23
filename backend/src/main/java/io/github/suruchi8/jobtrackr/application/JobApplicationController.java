package io.github.suruchi8.jobtrackr.application;

import io.github.suruchi8.jobtrackr.common.PageResponse;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {
    private final JobApplicationService service;
    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }



    @GetMapping
    public PageResponse<JobApplicationResponse> list(@AuthenticationPrincipal Jwt jwt,
                                                     @RequestParam(required = false) ApplicationStatus status,
                                                     @RequestParam(required = false) String q,
                                                     @ParameterObject @PageableDefault(size = 20,sort = "createdAt",
                                                     direction = Sort.Direction.DESC) Pageable pageable)
    {
        return service.search(userId(jwt),status,q,pageable);
    }

@GetMapping("/{id}")
public JobApplicationResponse get(@AuthenticationPrincipal Jwt jwt ,@PathVariable Long id){
        return service.get(userId(jwt), id);
}
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public JobApplicationResponse create(@AuthenticationPrincipal Jwt jwt ,@Valid @RequestBody JobApplicationRequest request){
       return service.create(userId(jwt), request);
}

@PutMapping("/{id}")
public JobApplicationResponse update(@AuthenticationPrincipal Jwt jwt
        ,@PathVariable Long id
        ,@Valid @RequestBody JobApplicationRequest request){
    return service.update(userId(jwt), id, request);
}
@PatchMapping("/{id}/status")
public JobApplicationResponse updateStatus(@AuthenticationPrincipal Jwt jwt
        ,@PathVariable Long id, @Valid @RequestBody StatusUpdateRequest request){
        return service.changeStatus(userId(jwt), id, request.status());
}
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void delete(@AuthenticationPrincipal Jwt jwt,@PathVariable Long id){
        service.delete(userId(jwt), id);
}

    private static Long userId(Jwt jwt) {
        return Long.valueOf(jwt.getSubject());
    }
}
