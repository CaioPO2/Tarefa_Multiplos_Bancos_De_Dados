/**
 * 
 */
package exercicio.dao.jpa;

import exercicio.dao.generic.jpa.GenericJpaDB1DAO;
import exercicio.domain.jpa.ProdutoJpa;

/**
 * @author rodrigo.pires
 *
 */
public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
