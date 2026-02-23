import { useEffect, useMemo, useState } from "react";
import "./App.css";
import { notasApi, tagsApi } from "./api";

function App() {
  const [notas, setNotas] = useState([]);
  const [tags, setTags] = useState([]);
  const [loading, setLoading] = useState(false);
  const [mensaje, setMensaje] = useState("");
  const [error, setError] = useState("");

  // Vista: todas / activas / archivadas
  const [vista, setVista] = useState("activas");
  const [filtroTag, setFiltroTag] = useState("");

  // Form nota
  const [formNota, setFormNota] = useState({
    titulo: "",
    contenido: "",
  });

  // Edición
  const [notaEditandoId, setNotaEditandoId] = useState(null);

  // Form tag
  const [nuevoTag, setNuevoTag] = useState("");

  // Select de tag por nota (para agregar)
  const [tagSeleccionadoPorNota, setTagSeleccionadoPorNota] = useState({});

  const hoy = useMemo(() => new Date().toISOString().slice(0, 10), []);

  const archivadaParam = useMemo(() => {
    if (vista === "activas") return false;
    if (vista === "archivadas") return true;
    return null; // todas
  }, [vista]);

  useEffect(() => {
    cargarTags();
    cargarNotas();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const limpiarMensajes = () => {
    setMensaje("");
    setError("");
  };

  const mostrarError = (e, fallback = "Ocurrió un error") => {
    console.error(e);
    const msg =
      e?.response?.data?.message ||
      e?.response?.data?.error ||
      e?.message ||
      fallback;
    setError(msg);
  };

  const cargarNotas = async (tag = filtroTag.trim(), vistaActual = vista) => {
    try {
      limpiarMensajes();
      setLoading(true);

      let data;
      const arch =
        vistaActual === "activas" ? false : vistaActual === "archivadas" ? true : null;

      if (tag) {
        data = await notasApi.filtrarPorTag(tag, arch);
      } else {
        data = await notasApi.listar(arch);
      }

      setNotas(data);
    } catch (e) {
      mostrarError(e, "No se pudieron cargar las notas");
    } finally {
      setLoading(false);
    }
  };

  const cargarTags = async () => {
    try {
      const data = await tagsApi.listar();
      setTags(data);
    } catch (e) {
      mostrarError(e, "No se pudieron cargar los tags");
    }
  };

  const handleSubmitNota = async (e) => {
    e.preventDefault();
    try {
      limpiarMensajes();

      if (!formNota.titulo.trim() || !formNota.contenido.trim()) {
        setError("Título y contenido son obligatorios");
        return;
      }

      if (notaEditandoId) {
        // Buscar nota actual para conservar algunos datos
        const notaActual = notas.find((n) => n.id === notaEditandoId);

        const payload = {
          titulo: formNota.titulo.trim(),
          contenido: formNota.contenido.trim(),
          archivada: notaActual?.archivada ?? false,
          fechaCreacion: notaActual?.fechaCreacion ?? hoy,
          fechaModificacion: hoy,
          tags: notaActual?.tags ?? [],
        };

        await notasApi.editar(notaEditandoId, payload);
        setMensaje("Nota editada correctamente");
      } else {
        const payload = {
          titulo: formNota.titulo.trim(),
          contenido: formNota.contenido.trim(),
          archivada: false,
          fechaCreacion: hoy,
          fechaModificacion: hoy,
          tags: [],
        };

        await notasApi.crear(payload);
        setMensaje("Nota creada correctamente");
      }

      setFormNota({ titulo: "", contenido: "" });
      setNotaEditandoId(null);
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo guardar la nota");
    }
  };

  const iniciarEdicion = (nota) => {
    setNotaEditandoId(nota.id);
    setFormNota({
      titulo: nota.titulo ?? "",
      contenido: nota.contenido ?? "",
    });
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  const cancelarEdicion = () => {
    setNotaEditandoId(null);
    setFormNota({ titulo: "", contenido: "" });
  };

  const eliminarNota = async (id) => {
    try {
      limpiarMensajes();
      await notasApi.eliminar(id);
      setMensaje("Nota eliminada");
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo eliminar la nota");
    }
  };

  const toggleArchivado = async (nota) => {
    try {
      limpiarMensajes();
      if (nota.archivada) {
        await notasApi.desarchivar(nota.id);
        setMensaje("Nota desarchivada");
      } else {
        await notasApi.archivar(nota.id);
        setMensaje("Nota archivada");
      }
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo cambiar el estado de archivado");
    }
  };

  const crearTag = async (e) => {
    e.preventDefault();
    try {
      limpiarMensajes();

      if (!nuevoTag.trim()) {
        setError("El nombre del tag es obligatorio");
        return;
      }

      await tagsApi.crear({ nombre: nuevoTag.trim() });
      setNuevoTag("");
      setMensaje("Tag creado");
      await cargarTags();
    } catch (e) {
      mostrarError(e, "No se pudo crear el tag");
    }
  };

  const eliminarTag = async (id) => {
    try {
      limpiarMensajes();
      await tagsApi.eliminar(id);
      setMensaje("Tag eliminado");
      await cargarTags();
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo eliminar el tag");
    }
  };

  const agregarTagANota = async (noteId) => {
    try {
      limpiarMensajes();
      const tagId = tagSeleccionadoPorNota[noteId];

      if (!tagId) {
        setError("Seleccioná un tag para agregar");
        return;
      }

      await notasApi.agregarTag(noteId, Number(tagId));
      setMensaje("Tag agregado a la nota");
      setTagSeleccionadoPorNota((prev) => ({ ...prev, [noteId]: "" }));
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo agregar el tag a la nota");
    }
  };

  const quitarTagDeNota = async (noteId, tagId) => {
    try {
      limpiarMensajes();
      await notasApi.quitarTag(noteId, tagId);
      setMensaje("Tag quitado de la nota");
      await cargarNotas();
    } catch (e) {
      mostrarError(e, "No se pudo quitar el tag de la nota");
    }
  };

  const aplicarFiltro = async () => {
    await cargarNotas(filtroTag, vista);
  };

  const limpiarFiltro = async () => {
    setFiltroTag("");
    await cargarNotas("", vista);
  };

  const onCambiarVista = async (nuevaVista) => {
    setVista(nuevaVista);
    await cargarNotas(filtroTag, nuevaVista);
  };

  return (
    <div className="app">
      <h1>Note App</h1>
      <p className="subtitulo">Bloc de notas - proyecto para portafolio personal</p>

      {mensaje && <div className="alert success">{mensaje}</div>}
      {error && <div className="alert error">{error}</div>}

      {/* FORM NOTA */}
      <section className="card">
        <h2>{notaEditandoId ? "Editar nota" : "Crear nota"}</h2>
        <form onSubmit={handleSubmitNota} className="form-col">
          <input
            type="text"
            placeholder="Título"
            value={formNota.titulo}
            onChange={(e) =>
              setFormNota((prev) => ({ ...prev, titulo: e.target.value }))
            }
          />
          <textarea
            placeholder="Contenido"
            rows={5}
            value={formNota.contenido}
            onChange={(e) =>
              setFormNota((prev) => ({ ...prev, contenido: e.target.value }))
            }
          />
          <div className="row">
            <button type="submit">
              {notaEditandoId ? "Guardar cambios" : "Crear nota"}
            </button>
            {notaEditandoId && (
              <button type="button" className="btn-secondary" onClick={cancelarEdicion}>
                Cancelar
              </button>
            )}
          </div>
        </form>
      </section>

      {/* TAGS */}
      <section className="card">
        <h2>Tags</h2>
        <form onSubmit={crearTag} className="row">
          <input
            type="text"
            placeholder="Ej: tesis, cocina, viajes"
            value={nuevoTag}
            onChange={(e) => setNuevoTag(e.target.value)}
          />
          <button type="submit">Crear tag</button>
        </form>

        <div className="tags-wrap">
          {tags.length === 0 ? (
            <p className="muted">No hay tags creados</p>
          ) : (
            tags.map((t) => (
              <span key={t.id} className="tag-item">
                {t.nombre}
                <button onClick={() => eliminarTag(t.id)} title="Eliminar tag">
                  x
                </button>
              </span>
            ))
          )}
        </div>
      </section>

      {/* FILTROS */}
      <section className="card">
        <h2>Listado de notas</h2>
        <div className="filtros">
          <div className="row">
            <label>Vista:</label>
            <select value={vista} onChange={(e) => onCambiarVista(e.target.value)}>
              <option value="activas">Activas</option>
              <option value="archivadas">Archivadas</option>
              <option value="todas">Todas</option>
            </select>
          </div>

          <div className="row">
            <label>Filtrar por tag:</label>
            <input
              type="text"
              placeholder="Ej: tesis"
              value={filtroTag}
              onChange={(e) => setFiltroTag(e.target.value)}
            />
            <button type="button" onClick={aplicarFiltro}>
              Filtrar
            </button>
            <button type="button" className="btn-secondary" onClick={limpiarFiltro}>
              Limpiar
            </button>
          </div>
        </div>
      </section>

      {/* LISTA NOTAS */}
      <section className="notas-grid">
        {loading ? (
          <p>Cargando...</p>
        ) : notas.length === 0 ? (
          <p className="muted">No hay notas para mostrar.</p>
        ) : (
          notas.map((nota) => (
            <article key={nota.id} className={`nota-card ${nota.archivada ? "archivada" : ""}`}>
              <div className="nota-header">
                <h3>{nota.titulo || "(Sin título)"}</h3>
                <span className={`estado ${nota.archivada ? "on" : "off"}`}>
                  {nota.archivada ? "Archivada" : "Activa"}
                </span>
              </div>

              <p className="contenido">{nota.contenido || "(Sin contenido)"}</p>

              <div className="fechas">
                <small>Creación: {nota.fechaCreacion || "-"}</small>
                <small>Modificación: {nota.fechaModificacion || "-"}</small>
              </div>

              <div className="tags-wrap">
                {(nota.tags || []).length === 0 ? (
                  <span className="muted">Sin tags</span>
                ) : (
                  nota.tags.map((t) => (
                    <span key={t.id} className="tag-item">
                      {t.nombre}
                      <button
                        onClick={() => quitarTagDeNota(nota.id, t.id)}
                        title="Quitar tag"
                      >
                        x
                      </button>
                    </span>
                  ))
                )}
              </div>

              <div className="row">
                <select
                  value={tagSeleccionadoPorNota[nota.id] || ""}
                  onChange={(e) =>
                    setTagSeleccionadoPorNota((prev) => ({
                      ...prev,
                      [nota.id]: e.target.value,
                    }))
                  }
                >
                  <option value="">Seleccionar tag...</option>
                  {tags.map((t) => (
                    <option key={t.id} value={t.id}>
                      {t.nombre}
                    </option>
                  ))}
                </select>
                <button onClick={() => agregarTagANota(nota.id)}>Agregar tag</button>
              </div>

              <div className="acciones">
                <button onClick={() => iniciarEdicion(nota)}>Editar</button>
                <button onClick={() => toggleArchivado(nota)}>
                  {nota.archivada ? "Desarchivar" : "Archivar"}
                </button>
                <button className="btn-danger" onClick={() => eliminarNota(nota.id)}>
                  Eliminar
                </button>
              </div>
            </article>
          ))
        )}
      </section>
    </div>
  );
}

export default App;