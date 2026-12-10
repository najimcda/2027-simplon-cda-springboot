package fr.simplon.domedespuys.eventlistener;

import fr.simplon.domedespuys.entities.SluggerInterface;
import fr.simplon.domedespuys.utils.Slugger;
import lombok.AllArgsConstructor;
import org.hibernate.event.spi.PreInsertEvent;
import org.hibernate.event.spi.PreInsertEventListener;
import org.hibernate.event.spi.PreUpdateEvent;
import org.hibernate.event.spi.PreUpdateEventListener;
import org.hibernate.persister.entity.EntityPersister;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class SluggerEventListener implements
        PreUpdateEventListener,
        PreInsertEventListener
{

    private Slugger slugger;

    @Override
    public boolean onPreInsert(PreInsertEvent event) {
        return handleSlug(event.getEntity(), event.getState(), event.getPersister());
    }

    @Override
    public boolean onPreUpdate(PreUpdateEvent event) {
        return handleSlug(event.getEntity(), event.getState(), event.getPersister());
    }

    private boolean handleSlug(Object object, Object[] state, EntityPersister persister) {
        if (object instanceof SluggerInterface entity) {
            String slug = slugger.slugify(entity.getFields());
            entity.setSlug(slug);
            String[] propertyNames = persister.getPropertyNames();
            for(int i = 0; i < propertyNames.length; i++){
                if("slug".equals(propertyNames[i])){
                    state[i] = slug;
                    break;
                }
            }
        }
        return false;
    }

}