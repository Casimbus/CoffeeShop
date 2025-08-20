package coffee.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.NavigableMap;
import java.util.TreeMap;

public class CoffeeOrderBoard {
    private static final Logger logger = LoggerFactory.getLogger(CoffeeOrderBoard.class);
    private final NavigableMap<Integer, Order> orders = new TreeMap<>();

    public void add(Order newOrder){
        if (newOrder == null) {
            logger.error("Attempt to add null order");
            return;
        }
        int num = newOrder.getNumber();
        logger.debug("Start add: number={}, name={}", num, newOrder.getPerson());
        if (orders.containsKey(num)) {
            logger.warn("the order {} already exists", num);
            return;
        }
        orders.put(num, newOrder);
        logger.info("the order {} was added", newOrder.getNumber());
    }

    public void deliver() {
        logger.info("starting delivery");
        try {
            if (orders.isEmpty()) {
                logger.warn("delivery requested but queue is empty");
                return;
            }

            Integer firstKey = orders.firstKey();
            orders.remove(firstKey);
            logger.info("the order {} was successfully delivered", firstKey);
        } catch (Exception e) {
            logger.error("unexpected error while delivering", e);
        }
    }

    public void deliver(int orderNum) {
        logger.info("starting delivery");
        try {

            Order removed = orders.remove(orderNum);
            if (removed == null) {
                logger.warn("delivery by number requested but order {} not found", orderNum);
                return;
            }

            logger.info("the order {} was successfully delivered", orderNum);
        } catch (Exception e) {
            logger.error("unexpected error while delivering", e);
        }
    }

    public String draw(){

        StringBuilder sb = new StringBuilder("Current state of queue:\n");
        for (Order o : orders.values()) {
            sb.append(o).append("\n");
        }
        logger.debug("draw with size={}", orders.size());
        return sb.toString();

    }
}
