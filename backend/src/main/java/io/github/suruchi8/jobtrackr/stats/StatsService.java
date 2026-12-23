package io.github.suruchi8.jobtrackr.stats;

import io.github.suruchi8.jobtrackr.application.ApplicationStatus;
import io.github.suruchi8.jobtrackr.application.JobApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class StatsService {
    public final JobApplicationRepository applications;

    public StatsService(JobApplicationRepository applications) {
        this.applications = applications;
    }
    public StatsResponse forUser(Long userId) {
        Map<ApplicationStatus,Long> byStatus = new EnumMap<>(ApplicationStatus.class);
            for (ApplicationStatus status : ApplicationStatus.values())
            {
               byStatus.put(status,0L);
             }
            for(JobApplicationRepository.StatusCount row:
            applications.countByStatus(userId)){
                byStatus.put(row.getStatus(),row.getCount());
            }
            long total = byStatus.values().stream().mapToLong(Long::longValue).sum();
            long sent = total - byStatus.get(ApplicationStatus.WISHLIST);
            long responses = byStatus.get(ApplicationStatus.INTERVIEW) +
                    byStatus.get(ApplicationStatus.OFFER) +
                    byStatus.get(ApplicationStatus.REJECTED);
            long interviews = byStatus.get(ApplicationStatus.INTERVIEW) +
                    byStatus.get(ApplicationStatus.OFFER);

            return new StatsResponse(total, percent(responses,sent),percent(interviews,sent),byStatus);
    }
    private static double percent(long part,long whole){
        if(whole == 0){
            return 0;
        }
        return Math.round(part * 1000.0 / whole) / 10.0;
    }
}
