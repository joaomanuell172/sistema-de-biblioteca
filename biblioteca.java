public void cadastrarLivro() {
        System.out.print("Informe o título do livro: ");
        String titulo = input.nextLine();
        System.out.print("Informe o autor do livro: ");
        String autor = input.nextLine();

        Livro novoLivro = new Livro(titulo, autor);
        livros.add(novoLivro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void realizarEmprestimo() {
        System.out.print("Informe o CPF do usuário: ");
        String cpf = input.nextLine();
        Usuario usuario = buscarCpf(cpf);

        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        System.out.print("Informe o título do livro: ");
        String titulo = input.nextLine();
        Livro livroAlvo = null;

        for (Livro l : livros) {
            if (l.getTitulo().equalsIgnoreCase(titulo) && !l.isEmprestado()) {
                livroAlvo = l;
                break;
            }
        }

        if (livroAlvo != null) {
            Emprestimo novoEmprestimo = new Emprestimo(usuario, livroAlvo);
            emprestimos.add(novoEmprestimo);
            livroAlvo.setEmprestado(true); // Marca o livro como indisponível
            System.out.println("Empréstimo realizado com sucesso para: " + usuario.getNome());
        } else {
            System.out.println("Livro não disponível ou não encontrado.");
        }
    }

    public void devolverEmprestimo() {
        System.out.print("Informe o título do livro a ser devolvido: ");
        String titulo = input.nextLine();
        boolean encontrado = false;

        for (Emprestimo e : emprestimos) {
            if (e.getLivro().getTitulo().equalsIgnoreCase(titulo) && e.isAtivo()) {
                e.getLivro().setEmprestado(false); // Libera o livro
                e.setAtivo(false); // Finaliza o registro de empréstimo
                encontrado = true;
                System.out.println("Devolução concluída com sucesso!");
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Empréstimo ativo não encontrado para este livro.");
        }
    }

    public void listarUsuarios() {
        System.out.println("\n--- Lista de Usuários ---");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (Usuario u : usuarios) {
                System.out.println(u.toString());
            }
        }
    }

    public void listarLivros() {
        System.out.println("\n--- Acervo da Biblioteca ---");
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro no acervo.");
        } else {
            for (Livro l : livros) {
                String status = l.isEmprestado() ? "[Emprestado]" : "[Disponível]";
                System.out.println(l.getTitulo() + " - " + l.getAutor() + " " + status);
            }
        }
    }

    public void listarEmprestimos() {
        System.out.println("\n--- Histórico de Empréstimos ---");
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo registrado.");
        } else {
            for (Emprestimo e : emprestimos) {
                String status = e.isAtivo() ? "Ativo" : "Devolvido";
                System.out.println("Livro: " + e.getLivro().getTitulo() + 
                                   " | Usuário: " + e.getUsuario().getNome() + 
                                   " | Status: " + status);
            }
        }
    }
    }
}
