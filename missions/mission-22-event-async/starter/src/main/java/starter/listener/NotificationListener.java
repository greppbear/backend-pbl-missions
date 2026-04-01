package starter.listener;

import lombok.RequiredArgsConstructor;
import starter.event.OrderCreatedEvent;
import starter.repository.NotificationRepository;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationListener {
    private final NotificationRepository notificationRepository;

    // TODO: 이 메서드를 비동기 이벤트 리스너로 구현하세요.
    //       OrderCreatedEvent를 수신하여 알림을 생성합니다.
    //       처리 지연을 시뮬레이션하기 위해 Thread.sleep(1000)을 포함하세요.
    public void handle(OrderCreatedEvent event) {
    }
}
