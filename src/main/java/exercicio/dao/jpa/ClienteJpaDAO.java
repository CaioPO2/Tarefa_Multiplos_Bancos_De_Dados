/**
 * 
 */
package exercicio.dao.jpa;

import exercicio.dao.generic.jpa.GenericJpaDB1DAO;
import exercicio.domain.jpa.ClienteJpa;

/**
 * @author rodrigo.pires
 *
 */
public class ClienteJpaDAO extends GenericJpaDB1DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
