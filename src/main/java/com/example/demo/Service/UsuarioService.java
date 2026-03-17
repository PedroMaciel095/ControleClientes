package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Usuario;
import com.example.demo.Repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	public List<Usuario> listarTodos() {
		return usuarioRepository.findAll();
	}

	public Usuario salvar(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	public Usuario buscarPorId(Long id) {
		Optional<Usuario> usuario = usuarioRepository.findById(id);

		if (usuario.isPresent()) {
			return usuario.get();
		} else {
			return null;
		}
	}

	public Usuario alterarUsuario(Long id, Usuario alterarU) {

		Optional<Usuario> existeUsuario = usuarioRepository.findById(id);

		if (existeUsuario.isPresent()) {
			Usuario usuario = existeUsuario.get();

			BeanUtils.copyProperties(alterarU, usuario, "id");

			return usuarioRepository.save(usuario);
		} else {
			return null;
		}
	}

	public void deletar(Long id) {
		usuarioRepository.deleteById(id);
	}
}