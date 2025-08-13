/**
 * 
 */
package exercicio.dao.jpa;

import exercicio.dao.generic.jpa.GenericJpaDB2DAO;
import exercicio.domain.jpa.ClienteJpa;

/**
 * @author rodrigo.pires
 *
 */
public class ClienteJpaDB2DAO extends GenericJpaDB2DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDB2DAO() {
		super(ClienteJpa.class);
	}

}
