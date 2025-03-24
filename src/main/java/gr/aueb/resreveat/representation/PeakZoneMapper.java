package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.PeakZone;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class PeakZoneMapper {

    public abstract PeakZoneRepresentation toRepresentation(PeakZone peakZone);

    public abstract PeakZone toModel(PeakZoneRepresentation peakZoneRepresentation);

    public abstract List<PeakZoneRepresentation> toRepresentationList(List<PeakZone> peakZones);

    public abstract List<PeakZone> toModelList(List<PeakZoneRepresentation> peakZones);
}
