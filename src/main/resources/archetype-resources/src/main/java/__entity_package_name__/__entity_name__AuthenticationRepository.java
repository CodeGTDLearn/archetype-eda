#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
package ${package}.${entity_package_name};

import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ${entity_name}AuthenticationRepository extends CrudRepository<${entity_name}, String> {
  Optional<${entity_name}> findByUsername(String username);
}
