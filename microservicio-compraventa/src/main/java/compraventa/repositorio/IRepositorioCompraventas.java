package compraventa.repositorio;


import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

import compraventa.dominio.CompraVenta;

@NoRepositoryBean
public interface IRepositorioCompraventas extends PagingAndSortingRepository<CompraVenta, String>{

}
