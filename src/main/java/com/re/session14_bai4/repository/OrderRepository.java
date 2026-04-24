package com.re.session14_bai4.repository;

import com.re.session14_bai4.model.Order;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class OrderRepository {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }


    public void save(Order order) {
        getSession().persist(order);
    }

    public List<Order> findExpiredOrders() {
        return getSession()
                .createQuery(
                        "FROM Order o WHERE o.status = 'PENDING' AND o.expiredAt < :now",
                        Order.class)
                .setParameter("now", LocalDateTime.now())
                .list();
    }


    public Order update(Order order) {
        return (Order) getSession().merge(order);
    }

    public Order findById(Long id) {
        return getSession().find(Order.class, id);
    }
}