package com.retailcloud.service.generic.config.module;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Slf4j
public class CustomThreadPoolExecutor extends ThreadPoolExecutor {
    static int counter = 0;


    public CustomThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit,
                                    ArrayDequeBlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
    }

    @Override
    protected void beforeExecute(Thread t, Runnable r) {
        counter++;
        super.beforeExecute(t, r);
        log.debug("------------------------- Before Execute: Start ---------------------------- " +
                "\n Thread " + t.getName() + " is about to execute task " + r.toString() +
                "\n Active Threads: " + this.getActiveCount() +
                "\n Total Threads Created: " + this.getTaskCount() +
                "\n Core Pool Size: " + this.getCorePoolSize() +
                "\n Task Queue Size: " + this.getQueue().size() +
                "\n Current Pool Size: " + this.getPoolSize() +
                "\n Current Counter: " + counter +
                "\n------------------------- Before Execute: End ----------------------------");
    }

    @Override
    protected void afterExecute(Runnable r, Throwable t) {
        counter--;
        super.afterExecute(r, t);
        log.debug("------------------------- After Execute: Start ----------------------------" +
            "\n Task " + r.toString() + " has completed." +
            "\n Active Threads: " + this.getActiveCount() +
            "\n Total Threads Created: " + this.getTaskCount() +
            "\n Core Pool Size: " + this.getCorePoolSize() +
            "\n Task Queue Size: " + this.getQueue().size() +
            "\n Current Pool Size: " + this.getPoolSize() +
            "\n Current Counter: " + counter +
            "\n------------------------- Before Execute: End ----------------------------");
    }

    @Override
    protected void terminated() {
        super.terminated();
        System.out.println("ThreadPoolExecutor is terminated");
    }
}