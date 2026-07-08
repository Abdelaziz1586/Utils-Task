package me.abdelaziz.tasks.utils.util.tpa;

import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class TPAUtil {

    private static final long REQUEST_DURATION = 60_000L;
    private static final Map<UUID, Request> REQUESTS = new ConcurrentHashMap<>();

    private TPAUtil() {
    }

    public static boolean sendRequest(final Player sender, final Player target) {
        final UUID senderId = sender.getUniqueId();
        final UUID targetId = target.getUniqueId();

        final Request previous = REQUESTS.get(targetId);
        if (previous != null && !previous.isExpired())
            return false;

        REQUESTS.put(targetId, new Request(
                senderId,
                targetId,
                System.currentTimeMillis() + REQUEST_DURATION
        ));

        return true;
    }

    public static Request getRequest(final Player target) {
        final Request request = REQUESTS.get(target.getUniqueId());

        if (request == null)
            return null;

        if (request.isExpired()) {
            REQUESTS.remove(target.getUniqueId());
            return null;
        }

        return request;
    }

    public static void accept(final Player target) {
        final Request request = getRequest(target);

        if (request != null)
            REQUESTS.remove(target.getUniqueId());
    }

    public static void deny(final Player target) {
        REQUESTS.remove(target.getUniqueId());
    }

    public record Request(
            UUID sender,
            UUID target,
            long expiresAt
    ) {

        public boolean isExpired() {
            return System.currentTimeMillis() >= expiresAt;
        }
    }

}