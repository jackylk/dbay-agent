package cloud.dbay.agent;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.task.AsyncTaskExecutor;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class VirtualThreadsConfigurationTest {

    private final AsyncTaskExecutor taskExecutor;

    VirtualThreadsConfigurationTest(
            @Qualifier("applicationTaskExecutor") AsyncTaskExecutor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    @Test
    void springTaskExecutorUsesVirtualThreads() throws Exception {
        assertThat(taskExecutor.submitCompletable(() -> Thread.currentThread().isVirtual()).get())
            .isTrue();
    }
}
