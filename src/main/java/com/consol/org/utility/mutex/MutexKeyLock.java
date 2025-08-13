package com.consol.org.utility.mutex;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@SuppressWarnings("unused")
@Component
@Scope("singleton")
@Slf4j
public class MutexKeyLock {

    private static final ReentrantLock pauseLock = new ReentrantLock();
    private static final Condition reactive = pauseLock.newCondition();

    private static final Set<String> criticalKeys = new HashSet<>();

    public void lock() {
        pauseLock.lock();
    }

    public void unlock() {
        pauseLock.unlock();
    }

    public void await() throws InterruptedException {
        reactive.await();
    }

    public void await(long time, TimeUnit unit) throws InterruptedException {
        this.lock();
        try{
            log.info("await: {}", reactive.await(time, unit));
        } finally {
            this.unlock();
        }
    }

    public void signal() {
        this.lock();
        try{
            reactive.signal();
        } finally {
            this.unlock();
        }
    }

    public void signalAll() {
        this.lock();
        try{
            reactive.signalAll();
        } finally {
            this.unlock();
        }
    }

    public boolean containsKeyIn(MutexKey mutexKey) {
        this.lock();
        try{
            return criticalKeys.contains(mutexKey.getSource())
                    || criticalKeys.contains(mutexKey.getDestination());
        } finally {
            this.unlock();
        }
    }

    public boolean containsKeyOut(MutexKey mutexKey) {
        this.lock();
        try{
            return criticalKeys.contains(mutexKey.getSource())
                    || criticalKeys.contains(mutexKey.getDestination())
                    || criticalKeys.contains(mutexKey.getProvider())
                    ;
        } finally {
            this.unlock();
        }
    }

    public void addKeyIn(MutexKey mutexKey) {
        if(mutexKey.getSource() != null) {
            criticalKeys.add(mutexKey.getSource());
        }

        if(mutexKey.getDestination() != null) {
            criticalKeys.add(mutexKey.getDestination());
        }
    }

    public void addKeyOut(MutexKey mutexKey) {
        if(mutexKey.getSource() != null) {
            criticalKeys.add(mutexKey.getSource());
        }

        if(mutexKey.getDestination() != null) {
            criticalKeys.add(mutexKey.getDestination());
        }

        if(mutexKey.getProvider() != null) {
            criticalKeys.add(mutexKey.getProvider());
        }

    }

    public void removeKey(MutexKey mutexKey) {
        if(mutexKey == null) return;

        criticalKeys.remove(mutexKey.getSource());
        criticalKeys.remove(mutexKey.getDestination());
        criticalKeys.remove(mutexKey.getProvider());
    }

    public void wakeUp(MutexKey mutexKey) {
        this.lock();
        try {
            this.removeKey(mutexKey);
            this.signalAll();
        } finally {
            this.unlock();
        }
    }

    public void displayCriticalAccounts() {
        Runnable runnable = () -> {
            Collection<String> str = new ArrayList<>(criticalKeys);
            log.info("\n\ndisplayCriticalAccounts: {}\n\n", String.join(" , ", str));
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }

}
