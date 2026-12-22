package usuarios.rest;

import java.net.URI;
import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.PATCH;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import dominio.Usuario;
import usuarios.dto.LoginRequest;
import usuarios.dto.UsuarioDTOGetId;
import usuarios.dto.UsuarioDTORegister;
import usuarios.dto.UsuarioDTOResponse;
import usuarios.dto.UsuariosDTOUpdate;
import usuarios.repositorio.EntidadNoEncontrada;
import usuarios.repositorio.RepositorioException;
import usuarios.servicio.FactoriaServicios;
import usuarios.servicios.IServicioUsuario;

@Path("usuarios")
public class ControladorUsuarios {
	
	private IServicioUsuario servicio = FactoriaServicios.getServicio(IServicioUsuario.class);
	
	@Context
	private UriInfo uriInfo;
	
	@Context
	private HttpServletRequest servletRequest;
	
	@GET
	@Path("{id}")
	@Produces({MediaType.APPLICATION_JSON})
	@RolesAllowed("USUARIO")
	public Response getUsuario(@PathParam("id") String id) throws Exception {
		
		return Response.status(Response.Status.OK).entity(new UsuarioDTOGetId(servicio.recuperarUsuario(id))).build();
	}
	

	@POST
	@Path("/create")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	@PermitAll
	public Response createUsuario(UsuarioDTORegister user) throws Exception {
		String id = servicio.registrarUsuario(user.getEmail(), user.getNombre(), 
				user.getApellidos(), user.getClave(), 
				LocalDate.parse(user.getFechaNacimiento()), user.getTelefono(),0,
				0, user.getGitHubLogin());
		URI nuevaURL = this.uriInfo.getAbsolutePathBuilder().path(id).build();
		return Response.created(nuevaURL).build();
	}
	
	@PATCH
	@Path("{id}/update")
	@Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	@RolesAllowed("USUARIO")
	public Response updateUsuario(UsuariosDTOUpdate userModified) throws Exception {
		LocalDate fechaNacimiento;
		if(userModified.getFechaNacimiento().equals("")) {
			fechaNacimiento = null;
		}else {
			fechaNacimiento = LocalDate.parse(userModified.getFechaNacimiento());
		}
	    servicio.modificarUsuario(
	            userModified.getId(),
	            userModified.getNombre(),
	            userModified.getApellidos(),
	            userModified.getClave(),
	            fechaNacimiento,
	            userModified.getTelefono()
	    );
	    
		return Response.status(Response.Status.NO_CONTENT).build();
	}

	
	@DELETE
	@Path("/delete/{id}")
	@RolesAllowed("USUARIO")
	public Response deleteUsuario(@PathParam("id") String id) throws RepositorioException, EntidadNoEncontrada {
		servicio.eliminarUsuario(id);
		return Response.status(Response.Status.NO_CONTENT).build();
	}
	
	@GET
	@Path("/ping")
    public String ping() {
        return "pong";
    }
	
	@POST
	@Path("/login")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@PermitAll
	public Response login(LoginRequest login) throws Exception{
		Usuario usuario = servicio.login(login.getUsername(), login.getClave());
		if (usuario == null) return Response.status(Response.Status.UNAUTHORIZED).build();
        return Response.ok(new UsuarioDTOResponse(usuario)).build();
	}
	
	@GET
	@Path("/github/{login}")
	@Produces({MediaType.APPLICATION_JSON})
	@PermitAll
	public Response getByGithub(@PathParam("login") String login) throws Exception {

	    Usuario usuario = servicio.buscarPorGitHub(login);

	    if (usuario == null) {
	        return Response.status(Response.Status.NOT_FOUND).build();
	    }

	    return Response.ok(new UsuarioDTOGetId(usuario)).build();
	}
	@GET
	@Path("/email/{email}")
	@Produces({MediaType.APPLICATION_JSON})
	@PermitAll
	public Response getByEmail(@PathParam("email") String email) throws Exception {

	    Usuario usuario = servicio.buscarUsuarioPorEmail(email);

	    if (usuario == null) {
	        return Response.status(Response.Status.NOT_FOUND).build();
	    }

	    return Response.ok(new UsuarioDTOGetId(usuario)).build();
	}
	
	
	@GET
	@Path("all")
	@Produces({MediaType.APPLICATION_JSON})
	@PermitAll
	public Response getAll() {
		try {
	        List<Usuario> usuarios = servicio.recuperarTodosUsuarios();
	        List<Map<String, String>> listaResumen = usuarios.stream()
	            .map(u -> {
	                Map<String, String> m = new HashMap<>();
	                m.put("id", u.getId());
	                m.put("nombre", u.getNombre());
	                return m;
	            })
	            .collect(Collectors.toList());
	        return Response.ok(listaResumen).build();
	    } catch (RepositorioException e) {
	        e.printStackTrace();
	        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
	                .entity("Error al recuperar usuarios").build();
	    } catch (IllegalArgumentException e) {
	        return Response.ok(Collections.emptyList()).build();
	    }
	}
	
}
