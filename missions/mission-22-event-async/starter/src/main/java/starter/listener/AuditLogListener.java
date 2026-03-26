package starter.listener;

import starter.event.OrderCreatedEvent;
import starter.repository.AuditLogRepository;
import org.springframework.stereotype.Component;

@Component
public class AuditLogListener {
    private final AuditLogRepository auditLogRepository;

    public AuditLogListener(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    // TODO: 이 메서드를 비동기 이벤트 리스너로 구현하세요.
    //       OrderCreatedEvent를 수신하여 감사 로그를 기록합니다.
    //       처리 지연을 시뮬레이션하기 위해 Thread.sleep(1000)을 포함하세요.
    public void handle(OrderCreatedEvent event) {
    }
}
