package br.mackenzie.RatingMusic.controller.dto;

import br.mackenzie.RatingMusic.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UserDTO(

        UUID id,

        @NotBlank(message = "O nome do usuario é obrigatorio!")
        @Size(min = 3, max = 30, message = "Quantidade de caracteres invalida!")
        String name,

        @NotBlank(message = "Email é obrigatorio!")
        @Email(message = "Email invalido!")
        String email,

        @NotBlank(message = "Senha é obrigatorio!")
        @Size(min = 6, max = 100, message = "Quantidade de caracteres invalida!")
        String password

) {

    //Metodo estatico auxiliar para criar um UserDTO a partir de um objeto User
    public static UserDTO fromEntity(User user){
        return new UserDTO(
                user.getId(),       //Copia o ID
                user.getName(),     //Copia o nome
                user.getEmail(),    //Copia o email
                null                //Senha não é copiada para segurança
        );
    }

    //Metodo para converter um UserDTO de voltar em uma entidade User
    public User toEntity(){
        User user = new User();
        user.setId(this.id());                  //Define o ID
        user.setName(this.name());              //Define o nome
        user.setEmail(this.email());            //Define o email
        user.setPassword(this.password());      //Define a senha (em um cenário real, a senha deve ser criptografada antes de ser armazenada)
        return user;
    }

}
