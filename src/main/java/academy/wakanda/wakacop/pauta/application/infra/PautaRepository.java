package academy.wakanda.wakacop.pauta.application.infra;

import academy.wakanda.wakacop.pauta.domain.Pauta;

public interface PautaRepository {
    Pauta salva(Pauta pauta);
}
