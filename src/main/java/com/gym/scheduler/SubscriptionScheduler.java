package com.gym.scheduler;

import com.gym.entity.User;
import com.gym.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SubscriptionScheduler {

    private final UserRepository userRepository;

    // ⏰ Runs every day at midnight
    @Scheduled(cron = "0 0 0 * * ?")
    public void expireSubscriptions() {

        List<User> users = userRepository.findAll();

        for (User user : users) {

            if (user.getSubscriptionEnd() != null &&
                user.getSubscriptionEnd().isBefore(LocalDateTime.now())) {

                user.setSubscription(null);
                user.setSubscriptionStart(null);
                user.setSubscriptionEnd(null);

                userRepository.save(user);
            }
        }

        System.out.println("Expired subscriptions cleared");
    }
}