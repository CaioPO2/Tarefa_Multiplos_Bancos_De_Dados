/**
 * 
 */
package exercicio.dao.jpa;

import exercicio.dao.generic.jpa.IGenericJapDAO;
import exercicio.domain.jpa.Persistente;

/**
 * @author rodrigo.pires
 *
 */
public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long>{

}
