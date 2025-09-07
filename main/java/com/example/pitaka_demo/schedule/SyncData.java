package com.example.pitaka_demo.schedule;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class SyncData {

    /**
     * 固定速率（fixedRate）：每隔固定时间执行一次，无论上次任务是否完成。
     * 单位：毫秒
     * 以下示例：每5秒执行一次
     */
    @Scheduled(fixedRate = 5000)
    public void taskWithFixedRate() {
        log.info("Fixed Rate Task :: Execution Time - {}", LocalDateTime.now());
    }

    /**
     * 固定延迟（fixedDelay）：在上次任务执行完成后，延迟固定时间再执行。
     * 单位：毫秒
     * 以下示例：上次任务完成后，延迟3秒再执行
     */
    @Scheduled(fixedDelay = 3000)
    public void taskWithFixedDelay() {
        try {
            // 模拟任务执行耗时2秒
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        log.info("Fixed Delay Task :: Execution Time - {}", LocalDateTime.now());
    }

    /**
     * 初始延迟（initialDelay）：应用启动后，延迟一段时间再开始第一次执行。
     * 与fixedRate或fixedDelay配合使用
     * 单位：毫秒
     * 以下示例：应用启动后延迟10秒开始执行，之后每2秒执行一次
     */
    @Scheduled(initialDelay = 10000, fixedRate = 2000)
    public void taskWithInitialDelay() {
        log.info("Task with Initial Delay :: Execution Time - {}", LocalDateTime.now());
    }

    /**
     * Cron表达式：功能最强大，可以指定非常复杂的时间规则。
     * 以下示例：每分钟的第30秒执行一次
     * 格式: [秒] [分] [小时] [日] [月] [周] [年] (年可省略)
     * 更多Cron例子:
     * "0 0 12 * * ?" 每天中午12点触发
     * "0 15 10 ? * *" 每天上午10:15触发
     * "0 0/5 * * * ?" 每5分钟触发一次
     */
    @Scheduled(cron = "30 * * * * ?")
    public void taskWithCronExpression() {
        log.info("Cron Expression Task :: Execution Time - {}", LocalDateTime.now());
    }
}
