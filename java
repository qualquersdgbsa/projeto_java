<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Projeto JavaScript – LAVÍNIA</title>
  <style>
    :root{--bg:#272a0f;--card:#190b20;--txt:#e5e7eb;--acc:#22c55e;--muted:#94a3b8}
    *{box-sizing:border-box}
    body{margin:0;font-family:system-ui,Segoe UI,Arial;background:linear-gradient(135deg,#0f172a,#111827);color:var(--txt)}
    header{padding:24px 16px;text-align:center;background:rgba(255,255,255,.05)}
    header h1{margin:0 0 8px;font-size:28px;color:var(--acc)}
    header p{margin:0;color:var(--muted)}
    .container{max-width:1000px;margin:0 auto;padding:16px}
    .grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(240px,1fr));gap:16px}
    .card{background:var(--card);border:1px solid rgba(255, 255, 255, 0.08);border-radius:16px;padding:16px;box-shadow:0 10px 30px rgba(0,0,0,.25)}
    .card h3{margin:0 0 8px;font-size:18px}
    .card p{margin:0 0 14px;color:var(--muted);min-height:40px}
    .btn{display:inline-block;width:100%;text-align:center;padding:10px 12px;border-radius:10px;border:0;background:var(--acc);color:#0b1220;font-weight:600;text-decoration:none}
    footer{padding:24px 16px;text-align:center;color:var(--muted);margin-top:20px;border-top:1px solid rgba(255,255,255,.08)}
    footer strong{color:var(--acc)}
  </style>
</head>
<body>
  <header>
    <h1>Projeto JavaScript – LAVÍNIA</h1>
    <p>Aprenda JS em 10 missões interativas 🚀</p>
  </header>

  <main class="container">
    <div class="grid">
      <!-- cards de missões (mantidos conforme antes) -->
      <div class="card">
        <h3>Missão 01 – Botões Básicos</h3>
        <p>Altere texto e cor usando DOM.</p>
        <a class="btn" href="missao01-botoes-basicos.html">Acessar</a>
      </div>
      <!-- ... demais missões ... -->
    </div>
  </main>

  <footer>
    <small>Desenvolvido por <strong>LAVÍNIA</strong> 💻</small>
  </footer>
</body>
</html>


<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 01 – Botões Básicos</title>
  <style>
    body{font-family:system-ui,Arial;padding:20px;background:#f8fafc}
    header{margin-bottom:16px;text-align:center}
    header h2{color:#22c55e}
    .card{border:1px solid #e6e6e6;border-radius:14px;padding:16px;max-width:560px;margin:0 auto;background:#fff}
    .btn{padding:10px 14px;border-radius:10px;border:0;cursor:pointer;background:#22c55e;color:#0b1220;font-weight:600;margin:4px}
    .link{display:inline-block;margin-bottom:14px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header>
    <h2>Projeto JavaScript – LAVÍNIA</h2>
  </header>

  <a class="link" href="index.html">← Voltar ao menu</a>

  <div class="card">
    <h2 id="titulo">Bem-vindo(a)!</h2>
    <p id="msg">Clique nos botões para interagir.</p>
    <button class="btn" onclick="mudarTexto()">Mudar texto</button>
    <button class="btn" onclick="mudarCor()">Mudar cor</button>
  </div>

  <footer>
    <small>Desenvolvido por <strong>LAVÍNIA</strong></small>
  </footer>

  <script>
    // Seleciona elementos pelo id e altera texto/estilo
    function mudarTexto(){
      document.getElementById('msg').textContent = 'Texto alterado com JS! ✅';
    }
    function mudarCor(){
      document.getElementById('titulo').style.color = '#0a7';
    }
  </script>
</body>
</html>


<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 02 – Eventos</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .box{border:1px dashed #999;padding:16px;border-radius:12px;max-width:560px;margin:0 auto;background:#fff}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – SeuNome</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="box">
    <p id="hover">Passe o mouse aqui 👀</p>
    <input id="nome" placeholder="Digite seu nome" />
    <p id="saida"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // addEventListener registra ouvintes para eventos
    const hover = document.getElementById('hover');
    const nome = document.getElementById('nome');
    const saida = document.getElementById('saida');
    hover.addEventListener('mouseover', ()=> hover.textContent='Uau! mouseover funcionou!');
    nome.addEventListener('input', ()=> saida.textContent=`Olá, ${nome.value||'...'}`);
  </script>
</body>

<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 03 – Adivinhação</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .card{border:1px solid #ddd;padding:16px;border-radius:12px;max-width:560px;margin:0 auto;background:#fff}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f2558}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="card">
    <h3>Adivinhe o número (1 a 10)</h3>
    <input id="palpite" type="number" min="1" max="10"/>
    <button id="btn">Tentar</button>
    <p id="resp"></p>
  </div>
  <footer><small>Desenvolvido por <strong>=LAVÍNIA</strong></small></footer>
  <script>
    // Gera número ao iniciar e compara com palpite
    let segredo = Math.floor(Math.random()*10)+1;
    document.getElementById('btn').onclick = ()=>{
      const n = Number(document.getElementById('palpite').value);
      const resp = document.getElementById('resp');
      if(!n) return resp.textContent='Digite um número válido.';
      if(n===segredo){ resp.textContent='Acertou! 🎉 Novo número gerado.'; segredo=Math.floor(Math.random()*10)+1; }
      else if(n>segredo){ resp.textContent='Menor...'; }
      else { resp.textContent='Maior...'; }
    }
  </script>
</body>
</html>



<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 04 – Pedra, Papel e Tesoura</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    button{margin:4px;padding:10px 14px;border-radius:10px;border:0;cursor:pointer;background:#22c55e;color:#0b1220;font-weight:600}
    .wrap{max-width:560px;margin:0 auto;background:#fff;border:1px solid #ddd;border-radius:12px;padding:16px}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="wrap">
    <h3>Pedra, Papel e Tesoura</h3>
    <div>
      <button onclick="jogar('pedra')">🪨 Pedra</button>
      <button onclick="jogar('papel')">📄 Papel</button>
      <button onclick="jogar('tesoura')">✂️ Tesoura</button>
    </div>
    <p id="out"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    const op=['pedra','papel','tesoura'];
    function jogar(user){
      const bot=op[Math.floor(Math.random()*3)];
      let r='';
      if(user===bot) r='Empate';
      else if((user==='pedra'&&bot==='tesoura')||(user==='papel'&&bot==='pedra')||(user==='tesoura'&&bot==='papel')) r='Você venceu!';
      else r='Você perdeu.';
      document.getElementById('out').textContent=`Você: ${user} | Bot: ${bot} → ${r}`;
    }
  </script>
</body>
</html>



<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 05 – Quiz Educacional</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .q{border:1px solid #ddd;padding:16px;border-radius:12px;max-width:620px;margin:0 auto;background:#fff}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="q">
    <h3>Qual é o resultado de 2 + 2?</h3>
    <label><input type="radio" name="a" value="3"> 3</label><br>
    <label><input type="radio" name="a" value="4"> 4</label><br>
    <label><input type="radio" name="a" value="5"> 5</label><br>
    <button id="verificar">Verificar</button>
    <p id="res"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // Lê opção marcada e compara com gabarito
    document.getElementById('verificar').onclick=()=>{
      const marcado=document.querySelector('input[name="a"]:checked');
      document.getElementById('res').textContent = !marcado? 'Escolha uma opção.' : (marcado.value==='4'?'Correto! ✅':'Tente novamente.');
    }
  </script>
</body>
</html>



<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 06 – Calculadora de Média</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .card{border:1px solid #ddd;padding:16px;border-radius:12px;max-width:560px;margin:0 auto;background:#fff}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="card">
    <h3>Calculadora de Média (0–10)</h3>
    <input id="n1" type="number" step="0.1" min="0" max="10" placeholder="Nota 1" />
    <input id="n2" type="number" step="0.1" min="0" max="10" placeholder="Nota 2" />
    <button onclick="calc()">Calcular</button>
    <p id="res"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // Converte entradas em números e calcula média
    const n1El=document.getElementById('n1');
    const n2El=document.getElementById('n2');
    const res=document.getElementById('res');
    function calc(){
      const n1=Number(n1El.value), n2=Number(n2El.value);
      if(isNaN(n1)||isNaN(n2)) return res.textContent='Preencha as notas.';
      const m=((n1+n2)/2).toFixed(1);
      res.textContent = m>=6? `Média ${m} – Aprovado(a) ✅` : `Média ${m} – Recuperação/Refazer`;
    }
  </script>
</body>
</html>



<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 07 – Lista de Tarefas</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .wrap{max-width:560px;margin:0 auto;background:#fff;border:1px solid #ddd;border-radius:12px;padding:16px}
    li{margin:6px 0}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="wrap">
    <h3>Tarefas de Estudo</h3>
    <input id="tarefa" placeholder="Ex.: Ler capítulo 1" />
    <button onclick="add()">Adicionar</button>
    <ul id="lista"></ul>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // Cria itens <li> dinamicamente e permite remover
    const lista=document.getElementById('lista');
    function add(){
      const t=document.getElementById('tarefa');
      if(!t.value.trim()) return;
      const li=document.createElement('li');
      li.textContent=t.value.trim()+" ";
      const del=document.createElement('button');
      del.textContent='Remover';
      del.onclick=()=> li.remove();
      li.appendChild(del);
      lista.appendChild(li);
      t.value='';
    }
  </script>
</body>
</html>



<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 08 – Semáforo</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .semaforo{display:flex;gap:10px;margin:0 auto 10px;max-width:560px}
    .luz{width:60px;height:60px;border-radius:50%;background:#333;opacity:.3}
    .on{opacity:1}
    .r{background:#e53935}.y{background:#fdd835}.g{background:#43a047}
    .wrap{max-width:560px;margin:0 auto;background:#fff;border:1px solid #ddd;border-radius:12px;padding:16px}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="wrap">
    <h3>Semáforo</h3>
    <div class="semaforo">
      <div id="r" class="luz r"></div>
      <div id="y" class="luz y"></div>
      <div id="g" class="luz g"></div>
    </div>
    <button onclick="iniciar()">Iniciar</button>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // Controla a ativação das luzes com setInterval
    let i=0, timer; const ord=['r','y','g'];
    function ligar(id){ ['r','y','g'].forEach(x=>document.getElementById(x).classList.remove('on')); document.getElementById(id).classList.add('on'); }
    function iniciar(){ clearInterval(timer); ligar('r'); i=0; timer=setInterval(()=>{ i=(i+1)%3; ligar(ord[i]); }, 1000); }
  </script>
</body>
</html>







<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 09 – Mini Chatbot</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .chat{border:1px solid #ddd;border-radius:12px;padding:12px;max-width:680px;margin:0 auto;background:#fff}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="chat">
    <h3>Chatbot Educacional</h3>
    <input id="pergunta" placeholder="Pergunte sobre estudo, horário, ajuda..." style="width:75%"/>
    <button onclick="responder()">Enviar</button>
    <p id="saida"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // IA de regras simples (sem servidor)
    function responder(){
      const q=(document.getElementById('pergunta').value||'').toLowerCase();
      let a='Não entendi. Pode reformular?';
      if(q.includes('estudar')) a='Estude 25–30 min e pause 5 min (Técnica Pomodoro).';
      else if(q.includes('horário')||q.includes('agenda')) a='Sugestão: 19h–20h30 de seg a qui.';
      else if(q.includes('ajuda')) a='Claro! Qual matéria? Posso indicar exercícios.';
      else if(q.includes('matem')) a='Use prática diária de problemas curtos e revise erros.';
      document.getElementById('saida').textContent=a;
    }
  </script>
</body>
</html>




📄 missao10


📄 missao10-memoria-lite.html (com header/footer)
<!DOCTYPE html>
<html lang="pt-br">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Missão 10 – Memória Lite</title>
  <style>
    body{font-family:Arial;padding:20px;background:#f8fafc}
    header{text-align:center;margin-bottom:16px}
    header h2{color:#22c55e}
    .grid{display:grid;grid-template-columns:repeat(4,70px);gap:10px;justify-content:center}
    .carta{width:70px;height:70px;display:flex;align-items:center;justify-content:center;border:1px solid #bbb;border-radius:10px;cursor:pointer;font-size:24px;background:#fff}
    .aberta{background:#d1ffd8}
    .wrap{max-width:560px;margin:0 auto;background:#fff;border:1px solid #ddd;border-radius:12px;padding:16px}
    .link{display:inline-block;margin-bottom:12px;text-decoration:none;color:#0f172a}
    footer{text-align:center;margin-top:20px;padding-top:10px;border-top:1px solid #ddd;color:#555}
    footer strong{color:#22c55e}
  </style>
</head>
<body>
  <header><h2>Projeto JavaScript – LAVÍNIA</h2></header>
  <a class="link" href="index.html">← Voltar ao menu</a>
  <div class="wrap">
    <h3>Memória – 2 pares</h3>
    <div class="grid" id="grid"></div>
    <p id="msg"></p>
  </div>
  <footer><small>Desenvolvido por <strong>LAVÍNIA</strong></small></footer>
  <script>
    // Embaralha, abre duas cartas e compara
    const valores=['🍎','🍎','⭐','⭐'];
    const cartas=valores.sort(()=>Math.random()-0.5);
    const grid=document.getElementById('grid');
    let aberto=[], travado=false, acertos=0;
    cartas.forEach((v,i)=>{
      const div=document.createElement('div');
      div.className='carta';
      div.dataset.valor=v; div.dataset.idx=i;
      div.onclick=()=> abrir(div);
      grid.appendChild(div);
    });
    function abrir(el){
      if(travado||el.classList.contains('aberta')) return;
      el.textContent=el.dataset.valor; el.classList.add('aberta');
      aberto.push(el);
      if(aberto.length===2){
        travado=true;
        setTimeout(()=>{
          const [a,b]=aberto;
          if(a.dataset.valor===b.dataset.valor){
            acertos++;
            if(acertos===2) msg.textContent='Parabéns! 🎉';
          } else {
            a.textContent=''; a.classList.remove('aberta');
            b.textContent=''; b.classList.remove('aberta');
          }
          aberto=[]; travado=false;
        },600);
      }
    }
  </script>
</body>
</html>
