package com.mycompany.iuran.controller;

import com.mycompany.iuran.model.Kegiatan;
import com.mycompany.iuran.model.User;
import com.mycompany.iuran.model.Warga;
import com.mycompany.iuran.model.Transaksi;
import com.mycompany.iuran.service.IuranService;
import com.mycompany.iuran.util.HibernateUtil;
import java.util.Collections;
import java.util.List;
import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IuranController {

    private final IuranService iuranService;

    public IuranController() {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        this.iuranService = context.getBean("iuranService", IuranService.class);
    }

    public User cekLogin(String username, String password) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM User WHERE username = :u AND password = :p", User.class)
                    .setParameter("u", username)
                    .setParameter("p", password)
                    .uniqueResult();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean simpanWarga(Warga w) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            org.hibernate.Transaction tx = session.beginTransaction();
            session.persist(w);
            tx.commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hapusWarga(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            org.hibernate.Transaction tx = session.beginTransaction();
            Warga w = session.get(Warga.class, id);
            if (w != null) {
                session.remove(w);
                tx.commit();
                return true;
            }
            tx.rollback();
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean cekWargaTerdaftar(String namaKk, String noRumah) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long jumlah = session.createQuery(
                "SELECT COUNT(w) FROM Warga w WHERE LOWER(TRIM(w.namaKk)) = LOWER(:nama) AND LOWER(TRIM(w.noRumah)) = LOWER(:rumah)",
                Long.class
            )
            .setParameter("nama", namaKk.trim())
            .setParameter("rumah", noRumah.trim())
            .uniqueResult();
            return jumlah != null && jumlah > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Warga> getListWarga() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Warga ORDER BY id DESC", Warga.class).list();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    public void simpanTransaksiIuran(Transaksi transaksi) {
        iuranService.simpanTransaksi(transaksi);
    }

    public List<Transaksi> getListTransaksi() {
        return iuranService.getSemuaTransaksi();
    }

    public long getTotalIuranTerkumpul() {
        long total = 0;
        for (Transaksi t : getListTransaksi()) {
            if ("Iuran".equalsIgnoreCase(t.getJenis())) {
                total += t.getNominal();
            }
        }
        return total;
    }

    public boolean simpanKegiatan(Kegiatan k) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            org.hibernate.Transaction tx = session.beginTransaction();
            session.persist(k);
            tx.commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hapusKegiatan(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            org.hibernate.Transaction tx = session.beginTransaction();
            Kegiatan k = session.get(Kegiatan.class, id);
            if (k != null) {
                session.remove(k);
                tx.commit();
                return true;
            }
            tx.rollback();
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Kegiatan> getListKegiatan() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Kegiatan ORDER BY id DESC", Kegiatan.class).list();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
