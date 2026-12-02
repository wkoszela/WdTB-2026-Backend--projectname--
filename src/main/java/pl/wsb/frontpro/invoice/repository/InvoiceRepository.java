package pl.wsb.frontpro.invoice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.frontpro.invoice.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
