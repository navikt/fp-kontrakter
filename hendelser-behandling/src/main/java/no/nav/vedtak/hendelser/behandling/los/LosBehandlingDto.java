package no.nav.vedtak.hendelser.behandling.los;

import jakarta.validation.constraints.NotNull;
import no.nav.vedtak.hendelser.behandling.Aksjonspunktstatus;
import no.nav.vedtak.hendelser.behandling.Aksjonspunkttype;
import no.nav.vedtak.hendelser.behandling.AktørId;
import no.nav.vedtak.hendelser.behandling.Behandlingsstatus;
import no.nav.vedtak.hendelser.behandling.Behandlingstype;
import no.nav.vedtak.hendelser.behandling.Behandlingsårsak;
import no.nav.vedtak.hendelser.behandling.Kildesystem;
import no.nav.vedtak.hendelser.behandling.Ytelse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record LosBehandlingDto(@NotNull UUID behandlingUuid,
                               @NotNull Kildesystem kildesystem,
                               @NotNull String saksnummer,
                               @NotNull Ytelse ytelse,
                               @NotNull AktørId aktørId,
                               @NotNull Behandlingstype behandlingstype,
                               @NotNull Behandlingsstatus behandlingsstatus,
                               @NotNull LocalDateTime opprettetTidspunkt,
                               LocalDateTime avsluttetTidspunkt,
                               String behandlendeEnhetId,
                               LocalDate behandlingsfrist,
                               String ansvarligSaksbehandlerIdent,
                               List<LosAksjonspunktDto> aksjonspunkt,
                               List<Behandlingsårsak> behandlingsårsaker,
                               boolean faresignaler,
                               boolean refusjonskrav,
                               // Inntil fagsak-merkingen er stabil - konverter til kontrakt-enum senere
                               // Foreløpig: EØS_BOSATT_NORGE, BOSATT_UTLAND, SAMMENSATT_KONTROLL, DØD, NÆRING, PRAKSIS_UTSETTELSE,
                               //            BARE_FAR_RETT, GRUPPE2, HASTER
                               List<String> saksegenskaper,
                               LosForeldrepengerDto foreldrepengerDto,
                               // Inntil kriteriene er stabil - konverter til kontrakt-enum senere
                               // Foreløpig: SYKDOMSVURDERING, FARESIGNALER, DIREKTE_UTBETALING, REFUSJONSKRAV, MOR_UKJENT_UTLAND,
                               //            TILBAKEKREVING_SENDT_VARSEL, TILBAKEKREVING_OVER_FIRE_RETTSGEBYR
                               List<String> behandlingsegenskaper,
                               LosTilbakeDto tilbakeDto,
                               String ansvarligBeslutterIdent) {

    public record LosAksjonspunktDto(String definisjon, Aksjonspunkttype type, Aksjonspunktstatus status, LocalDateTime fristTid) { }

    public record LosForeldrepengerDto(LocalDate førsteUttakDato) { }

    public record LosTilbakeDto(BigDecimal feilutbetaltBeløp, LocalDate førsteFeilutbetalingDato) { }

}