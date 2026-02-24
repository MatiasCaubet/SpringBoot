import axios from "axios";

const api = axios.create({
  headers: {
    "Content-Type": "application/json",
  },
});

export const notasApi = {
  listar: async (archivada = null) => {
    const params = {};
    if (archivada !== null && archivada !== undefined) {
      params.archivada = archivada;
    }
    const res = await api.get("/notas", { params });
    return res.data;
  },

  crear: async (nota) => {
    const res = await api.post("/notas/crear", nota);
    return res.data;
  },

  editar: async (id, nota) => {
    const res = await api.put(`/notas/${id}`, nota);
    return res.data;
  },

  eliminar: async (id) => {
    await api.delete(`/notas/${id}`);
  },

  archivar: async (id) => {
    const res = await api.patch(`/notas/${id}/archivar`);
    return res.data;
  },

  desarchivar: async (id) => {
    const res = await api.patch(`/notas/${id}/desarchivar`);
    return res.data;
  },

  agregarTag: async (noteId, tagId) => {
    const res = await api.post(`/notas/${noteId}/tags/${tagId}`);
    return res.data;
  },

  quitarTag: async (noteId, tagId) => {
    const res = await api.delete(`/notas/${noteId}/tags/${tagId}`);
    return res.data;
  },

  filtrarPorTag: async (tag, archivada = null) => {
    const params = { tag };
    if (archivada !== null && archivada !== undefined) {
      params.archivada = archivada;
    }
    const res = await api.get("/notas/filtrar", { params });
    return res.data;
  },
};

export const tagsApi = {
  listar: async () => {
    const res = await api.get("/tags");
    return res.data;
  },

  crear: async (tag) => {
    const res = await api.post("/tags/crear", tag);
    return res.data;
  },

  eliminar: async (id) => {
    await api.delete(`/tags/${id}`);
  },
};