package com.teste.exceptions;


public class UsernameNotFoundException extends NegocioException {
	
	private static final long serialVersionUID = 1L;

	public UsernameNotFoundException(String mensagem) {
		super(mensagem);
	}

}
