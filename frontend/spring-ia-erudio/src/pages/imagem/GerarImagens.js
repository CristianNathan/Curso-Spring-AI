import React from "react";
import api from "../../services/api"; 
import { useState } from "react";


function GerarImagens() {
  const[prompt, setPrompt] = useState('');
  const[imageUrls, setImagensUrls] = useState([]);

  const gerarImagens = async () => {}

  return (
    <div>
      <h2>Gerar Imagens</h2>
      <input
        type="text"
        value={prompt}
        onChange={(e) => setPrompt(e.target.value)}
        placeholder="Insira um prompt para gerar as imagens"
      />
      <button onClick={gerarImagens}>Gerar as Imagens</button>
      <div className="image-grid">
        {imageUrls.map((url, index) => (
          <img key={index} src={url} alt={`Gerada ${index + 1}`} />
        ))}
        {[...Array(4 - imageUrls.length)].map((_, index) => (
          <div key={index+imageUrls.length} 
          className="empty-image-slot">
          </div>
        ))
        }
      </div>
    </div>
  );
}
export default GerarImagens;