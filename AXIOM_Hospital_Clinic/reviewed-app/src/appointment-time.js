export function isUpcoming(appointment,now=Date.now()) {
  return !['CANCELLED','COMPLETED','NO_SHOW'].includes(appointment.status)
    && new Date(appointment.date+'T'+appointment.startTime.slice(0,5)+':00+05:30').getTime()>now;
}
