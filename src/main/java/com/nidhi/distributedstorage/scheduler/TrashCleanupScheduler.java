package com.nidhi.distributedstorage.scheduler;

import com.nidhi.distributedstorage.service.TrashService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TrashCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(TrashCleanupScheduler.class);

    private final TrashService trashService;

    public TrashCleanupScheduler(TrashService trashService) {
        this.trashService = trashService;
    }

    /**
     * Runs every day at 02:00 server time and permanently purges any
     * trashed file whose retention period has expired.
     */
    @Scheduled(cron = "${trash.cleanup.cron:0 0 2 * * *}")
    public void cleanupExpiredTrash() {

        try {
            int purged = trashService.purgeExpired();

            if (purged > 0) {
                log.info("Scheduled trash cleanup completed: {} file(s) purged", purged);
            }

        } catch (Exception e) {
            log.error("Scheduled trash cleanup failed: {}", e.getMessage(), e);
        }
    }

}
